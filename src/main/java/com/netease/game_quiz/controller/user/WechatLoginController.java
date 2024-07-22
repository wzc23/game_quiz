package com.netease.game_quiz.controller.user;

import com.netease.game_quiz.service.user.WechatLoginService;
import lombok.extern.slf4j.Slf4j;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@Slf4j
@RestController
@RequestMapping("/api/quiz/user/login")
public class WechatLoginController {

    @Autowired
    private WechatLoginService wechatLoginService;
    @RequestMapping("/check")
    public void receiveWxToken(HttpServletRequest request, HttpServletResponse response) throws Exception{
        wechatLoginService.reeiveWxToken(request, response);
    }

    @GetMapping("/qrcode")
    public String getQrcode() {
        return wechatLoginService.getQrcode();
    }


    @GetMapping("/receive_code")
    public String receiveCode(String code, String state) {
        return wechatLoginService.receiveCode(code, state);
    }

}
