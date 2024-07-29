package com.netease.game_quiz;

import org.springframework.boot.Banner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class GameQuizApplication {

    public static void main(String[] args) {
        SpringApplication application = new SpringApplication(GameQuizApplication.class);
        application.setBannerMode(Banner.Mode.OFF);
        application.run(args);
    }

}
