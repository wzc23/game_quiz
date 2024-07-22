package com.netease.game_quiz.service.user;

import com.alibaba.fastjson.JSONObject;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;
import java.util.Random;

@Service
public class WechatLoginService {
    private static final String appId = "wx049d9681448147be";
    private static final String appSecret = "5b553afb19e5c274df789413e4069f4b";
    private static final String redirectUri = "https://137a-103-126-92-182.ngrok-free.app/api/quiz/user/login/receive_code";
    private static final String applyAccessTokenUrl = "https://graph.qq.com/oauth2.0/token";
    private static final String getUserInfoUrl = "https://graph.qq.com/user/get_user_info";
    private static final String getUserOpenIDUrl="https://graph.qq.com/oauth2.0/me";
    private final static Random random = new Random();

    public JSONObject applyCode(@RequestParam Map<String, String> map) {
        System.out.println("applyCode");
        JSONObject params = new JSONObject();
        params.put("appid", appId);
        return params;
    }
}
