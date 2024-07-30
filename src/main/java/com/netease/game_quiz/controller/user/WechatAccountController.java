package com.netease.game_quiz.controller.user;

import com.netease.game_quiz.common.properties.JwtProperties;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.common.utils.JwtUtil;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.pojo.vo.UserVO;
import com.netease.game_quiz.repository.mapper.UserMapper;
import com.netease.game_quiz.service.user.WechatLoginService;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/quiz/user")
public class WechatAccountController {

    @Autowired
    private WechatLoginService wechatLoginService;

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private JwtProperties jwtProperties;

    @GetMapping ("/login/check")
    public void receiveWxToken(HttpServletRequest request, HttpServletResponse response) throws Exception{
        wechatLoginService.reeiveWxToken(request, response);
    }

    @GetMapping("/login/qrcode")
    public String getQrcode() {
        return wechatLoginService.getQrcode();
    }


    @GetMapping("/login/receive_code")
//    public Result<String> receiveCode(String code, String state) {
//        return Result.success(code);
//    }
    public Result<UserVO> receiveCode(String code, String state) {
        System.out.println("receiveCode code: " + code + " state: " + state);
        log.info("receiveCode code: " + code + " state: " + state);

        User user = wechatLoginService.receiveCode(code, state);

        Map<String, Object> claims = new HashMap<>();
        claims.put("userId", user.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getUserSecretKey(),
                jwtProperties.getUserTtl(),
                claims);

        UserVO userVO = UserVO.builder()
                .id(user.getId())
                .name(user.getName())
                .avatar(user.getAvatar())
                .online(user.getOnline())
                .score(user.getScore())
                .token(token)
                .build();

        return Result.success(userVO);
    }

    @GetMapping("/logout/{id}")
    public Result logout(@PathVariable Integer id) {
        userMapper.updateOnlineById(0, id);
        return Result.success();
    }

}
