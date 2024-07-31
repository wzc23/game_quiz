package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.ScoreDetail;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;

@Mapper
public interface ScoreDetailMapper {

    @Insert("INSERT INTO score_detail (user_id, contest_id, score, source, score_change, time) VALUES " +
            "(#{userId}, #{contestId}, #{score}, #{source}, #{scoreChange}, #{time})")
    void insert(ScoreDetail scoreDetail);

    @Update("UPDATE score_detail SET source = #{source}, score_change = #{scoreChange}, " +
            "time = #{time}, score = #{score} WHERE user_id = #{userId} and contest_id = #{contestId}")
    void updateByUserIdandContestId(@Param("userId") Integer userId, @Param("contestId")Integer contestId, @Param("source") Integer source,
                        @Param("scoreChange") Integer scoreChange, @Param("time") LocalDateTime time,
                        @Param("score") Integer score);
}
