package com.netease.game_quiz.controller;


import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class UserController {
    @Autowired
    private UserService userService;
    @GetMapping("/getusers")
    public List<User> getlist() {
        return userService.getlist();
    }

}
