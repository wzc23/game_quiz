package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.GuessRecord;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface GuessRecordMapper {

    @Insert("INSERT INTO guess_record (user_id, contest_id, team_id, use_score, score_change, time) VALUES " +
            "(#{userId}, #{contestId}, #{teamId}, #{useScore}, #{scoreChange}, #{time})")
    void insert(GuessRecord guessRecord);

    @Select("SELECT contest_id FROM guess_record WHERE user_id = #{userId}")
    List<Integer> selectContestIdsByUserId(Integer userId);

    @Select("SELECT * FROM guess_record WHERE user_id = #{userId}")
    List<GuessRecord> selectByUserId(Integer id);

    @Update("UPDATE guess_record SET status = #{status} WHERE contest_id = #{contestId}")
    void updateStatusByContestId(@Param("contestId") Integer contestId, @Param("status") Integer status);

    @Select("SELECT * FROM guess_record WHERE contest_id = #{contestId}")
    List<GuessRecord> getByContestId(Integer contestId);

    @Update("UPDATE guess_record SET status = #{status}, score_change = #{scoreChange} WHERE id = #{id}")
    void updateById(@Param("id") Integer id, @Param("status") Integer status, @Param("scoreChange") Integer scoreChange);
}
