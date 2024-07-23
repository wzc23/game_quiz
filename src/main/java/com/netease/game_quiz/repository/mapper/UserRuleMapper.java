package com.netease.game_quiz.repository.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserRuleMapper {

    @Select("SELECT rule FROM activity_rule WHERE id = 1")
    String getRule();

}
