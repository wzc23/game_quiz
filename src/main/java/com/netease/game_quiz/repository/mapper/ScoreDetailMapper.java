package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.ScoreDetail;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ScoreDetailMapper {

    @Insert("INSERT INTO score_detail (user_id, score, source, score_change, time) VALUES " +
            "(#{userId}, #{score}, #{source}, #{scoreChange}, #{time})")
    void insert(ScoreDetail scoreDetail);
}
