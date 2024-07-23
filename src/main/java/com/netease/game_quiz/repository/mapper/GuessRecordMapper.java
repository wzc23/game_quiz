package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.GuessRecord;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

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
}
