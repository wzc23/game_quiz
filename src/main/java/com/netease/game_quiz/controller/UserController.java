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

    @GetMapping("/getuser/{id}")
    public User getuser(@PathVariable("id") long id) {
        return userService.getById(id);
    }

    @PostMapping("/adduser")
    public Result addUser(@RequestBody User user) {
        userService.addUser(user);
        return Result.success();
    }
}
