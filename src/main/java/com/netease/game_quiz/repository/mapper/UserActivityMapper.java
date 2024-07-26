package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.pojo.entity.UserActivity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface UserActivityMapper {

    @Select("SELECT * FROM activity_user WHERE user_id = #{userId} AND create_time >= CURRENT_DATE()" +
            "AND create_time < CURRENT_DATE() + INTERVAL 1 DAY")
    List<UserActivity> selectByUserId(Integer userId);

    @Select("SELECT * FROM activity_user WHERE user_id = #{userId} AND activity_id = #{activityId} AND create_time >= CURRENT_DATE()" +
            "AND create_time < CURRENT_DATE() + INTERVAL 1 DAY")
    UserActivity selectByUserandActivity(@Param("userId") Integer userId,@Param("activityId")  Integer activityId);

    @Select("SELECT * FROM activity AND create_time >= CURRENT_DATE()" +
            "AND create_time < CURRENT_DATE() + INTERVAL 1 DAY")
    List<Activity> activityQuery();

    @Update("UPDATE activity_user set reward = 2 WHERE  user_id = #{userId} AND activity_id = #{activityId}")
    void claimRewards(@Param("userId") Integer userId,@Param("activityId")  Integer activityId);

}
