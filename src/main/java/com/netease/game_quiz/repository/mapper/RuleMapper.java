package com.netease.game_quiz.repository.mapper;

import com.github.pagehelper.Page;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Rule;
import com.netease.game_quiz.pojo.entity.Team;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

@Mapper
public interface RuleMapper {

    @Select("SELECT rule FROM activity_rule WHERE id = 1")
    String getRule();

    @Select("UPDATE activity_rule SET rule = #{rule} WHERE id = 1")
    void updateRule(String rule);
}
