package com.netease.game_quiz.service;

import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.repository.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserMapper userMapper;

    public List<User> getlist() {
        return userMapper.getlist();
    }

    public User getById(long id) {
        return userMapper.getById(id);
    }

    public void addUser(User user) {
        userMapper.addUser(user);
    }
}
