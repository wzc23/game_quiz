package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.pojo.entity.UserActivity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface UserActivityMapper {

    @Select("SELECT * FROM activity_user WHERE user_id = #{userId}")
    List<UserActivity> selectByUserId(Integer userId);

    @Select("SELECT * FROM activity")
    List<Activity> activityQuery();

}
