package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.pojo.entity.UserActivity;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface UserActivityMapper {

    @Select("SELECT * FROM activity_user WHERE user_id = #{userId}")
    List<UserActivity> selectByUserId(Integer userId);

    @Select("SELECT * FROM activity_user WHERE user_id = #{userId} AND activity_id = #{activityId}")
    List<UserActivity> selectByUserandActivity(@Param("userId") Integer userId,@Param("activityId")  Integer activityId);

    @Select("SELECT * FROM activity")
    List<Activity> activityQuery();

    @Update("UPDATE activity_user set reward = 2 WHERE  user_id = #{userId} AND activity_id = #{activityId}")
    void claimRewards(@Param("userId") Integer userId,@Param("activityId")  Integer activityId);

    @Insert("INSERT INTO activity_user(user_id , activity_id, reward)" +
            "VALUES(#{userId}, #{activityId}, 1)")
    void insertRecord(@Param("userId") Integer userId,@Param("activityId")  Integer activityId);

}
