package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.dto.TeamDTO;
import com.netease.game_quiz.pojo.entity.Odds;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.repository.mapper.RuleMapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RuleService {

    @Autowired
    private RuleMapper ruleMapper;

    public String getRule() {
        return ruleMapper.getRule();
    }

    public void updateRule(String rule) {
        if(ruleMapper.countRules()==0)
        {
            ruleMapper.addRule(rule);
        }
        else
        {
            ruleMapper.updateRule(rule);
        }

    }

}
