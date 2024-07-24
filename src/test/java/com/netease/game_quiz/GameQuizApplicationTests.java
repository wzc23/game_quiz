package com.netease.game_quiz;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

@SpringBootTest
class GameQuizApplicationTests {

    @Test
    void contextLoads() {
        try {
            System.out.println(URLEncoder.encode("http://ip52p2.natappfree.cc/api/quiz/user/login/receive_code", "UTF-8"));
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
    }

}
