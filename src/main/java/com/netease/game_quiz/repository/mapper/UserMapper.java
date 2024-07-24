package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.pojo.entity.User;
import io.swagger.models.auth.In;
import org.apache.ibatis.annotations.*;

import java.util.List;


@Mapper
public interface UserMapper {

    List<User> getlist();


    @Select("SELECT * FROM user where openid = #{openId}")
    User selectByOpenId(String openId);

    @Insert("INSERT INTO user(openid, name, online, avatar) VALUES(#{openid}, #{name}, #{online}, #{avatar})")
    void insert(User user);

    @Select("SELECT * FROM user WHERE id = #{id}")
    User selectById(Integer id);

    @Update("UPDATE user SET online = #{online} WHERE id = #{id}")
    void updateOnlineById(@Param("online") Integer online, @Param("id") Integer id);

    @Update("UPDATE user SET score = #{score} WHERE id = #{userId}")
    void updateScoreById(@Param("userId") Integer userId, @Param("score") Integer score);

    @Update("UPDATE user SET score = score + #{winScore} WHERE id = #{userId}")
    void updateScore(@Param("userId") Integer userId, @Param("winScore") Integer winScore);
}
