package com.netease.game_quiz.service.user;

import cn.hutool.extra.qrcode.QrCodeUtil;
import cn.hutool.extra.qrcode.QrConfig;
import com.alibaba.fastjson.JSON;
import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.common.utils.HttpRequestUtil;
import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.pojo.entity.UserActivity;
import com.netease.game_quiz.pojo.entity.WechatToken;
import com.netease.game_quiz.repository.mapper.ActivityMapper;
import com.netease.game_quiz.repository.mapper.UserActivityMapper;
import com.netease.game_quiz.repository.mapper.UserMapper;
import org.apache.commons.codec.digest.DigestUtils;
import org.apache.http.HttpEntity;
import org.apache.http.HttpResponse;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;


@Service
public class WechatLoginService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ActivityMapper activityMapper;

    @Autowired
    private UserActivityMapper userActivityMapper;

    private static final String TOKEN = "wxLoginToken";
    private static final String APPID = "wxc66dac49ffa2baf1";
    private static final String APPSECRET = "0725ff157a4d44d8b796dbbee9a41a59";
    private static final String REDIRECT_URI = "http://2h4b6z.natappfree.cc/api/quiz/user/login/receive_code";
    private static final String SCOPE = "snsapi_userinfo";

    public void reeiveWxToken(HttpServletRequest request, HttpServletResponse response) {
        String signature = request.getParameter("signature");
        String timestamp = request.getParameter("timestamp");
        String nonce = request.getParameter("nonce");
        String echostr = request.getParameter("echostr");
        System.out.println("signature: " + signature);
        System.out.println("timestamp: " + timestamp);
        System.out.println("nonce: " + nonce);
        System.out.println("echostr: " + echostr);
        String[] params = new String[]{nonce,timestamp,TOKEN};
        Arrays.sort(params);
        String signatureResult = DigestUtils.sha1Hex(params[0]+params[1] + params[2]);
        //校验签名
        if(!signatureResult.equals(signature)) {
            throw new RuntimeException("signature is not the same wechat signature is " + signature + " signatureResult is " + signatureResult);
        }
        try {
            response.getWriter().write(echostr);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getQrcode() {
        String qrCode = "";
        String content = "https://open.weixin.qq.com/connect/oauth2/authorize?" +
                "appid=APPID" +
                "&redirect_uri=" + REDIRECT_URI +
                "&response_type=code" +
                "&scope=" + SCOPE +
                "&state=2467#wechat_redirect";
        QrConfig qrConfig = new QrConfig(200, 200);
        qrCode = QrCodeUtil.generateAsBase64(content, qrConfig, "png");
        return qrCode;
    }

    public User receiveCode(String code, String state) {
        System.out.println("code: " + code);
        String url = "https://api.weixin.qq.com/sns/oauth2/access_token?" +
                "appid=" + APPID +
                "&secret=" + APPSECRET +
                "&code=" + code +
                "&grant_type=authorization_code";

        //发送get请求
        HttpResponse httpResponse = HttpRequestUtil.doGet(url);
        int statusCode = httpResponse.getStatusLine().getStatusCode();

        if (statusCode == 200) {
            HttpEntity entity = httpResponse.getEntity();
            try {
                // 获取access_token和openid
                String entityStr = EntityUtils.toString(entity);  // Json格式字符串
                WechatToken wechatToken = JSON.parseObject(entityStr, WechatToken.class);
                String accessToken = wechatToken.getAccess_token();
                String openId = wechatToken.getOpenid();

                // 获取用户信息
                url = "https://api.weixin.qq.com/sns/userinfo?" +
                        "access_token=" + accessToken +
                        "&openid=OPENID" + openId +
                        "&lang=zh_CN";
                httpResponse = HttpRequestUtil.doGet(url);
                entity = httpResponse.getEntity();
                String userStr = EntityUtils.toString(entity, "UTF-8");  // Json格式字符串
                String nickname = JSON.parseObject(userStr).getString("nickname");
                String headImgUrl = JSON.parseObject(userStr).getString("headimgurl");
                System.out.println("userStr: " + userStr);
                System.out.println("nickname: " + nickname);
                System.out.println("headImgUrl: " + headImgUrl);
                System.out.println("openId: " + openId);
                if (nickname.isEmpty()) {
                    throw new BaseException("获取微信用户信息失败，请重新登录！");
                }

                // 判断用户是否存在
                User user = userMapper.selectByOpenId(openId);
                // 用户已存在
                if (user != null) {
                    userMapper.updateOnlineById(1,user.getId());
//                    return user;
                } else {
                    // 用户不存在，新增用户
                    user = User.builder()
                            .name(nickname)
                            .avatar(headImgUrl)
                            .openid(openId)
                            .online(1).build();
                    userMapper.insert(user);
                }
                User loginUser = userMapper.selectByOpenId(openId);
                Integer userId = loginUser.getId();
                List<Integer> activityIds = activityMapper.getByCondition(1,1);
                if(activityIds.size()>0)
                {
                    Integer activityId = activityIds.get(0);
                    List<UserActivity> userActivities = userActivityMapper.selectByUserandActivity(userId,activityId);
                    // 获取今天的开始和结束时间
                    LocalDate today = LocalDate.now();
                    Date todayStart = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
                    Date todayEnd = Date.from(today.atTime(23, 59, 59, 999_999_999).atZone(ZoneId.systemDefault()).toInstant());
                    // 筛选出创建时间在今天的记录
                    List<UserActivity> todayActivities =userActivities.stream()
                            .filter(activity -> activity.getCreateTime().after(todayStart) && activity.getCreateTime().before(todayEnd))
                            .collect(Collectors.toList());
                    if(todayActivities.isEmpty())
                    {
                        userActivityMapper.insertRecord(userId,activityId);
                    }
                }
                return user;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
        return null;
    }


}
