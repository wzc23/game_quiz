package com.netease.game_quiz.service.user;

import com.netease.game_quiz.repository.mapper.UserRuleMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserRuleService {

    @Autowired
    private UserRuleMapper userRuleMapper;

    public String getRule() {
        return userRuleMapper.getRule();
    }

}
