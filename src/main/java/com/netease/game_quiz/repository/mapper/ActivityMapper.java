package com.netease.game_quiz.repository.mapper;

import com.github.pagehelper.Page;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Activity;
import io.swagger.models.auth.In;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ActivityMapper {

    @Select("SELECT * FROM activity")
    Page<Activity> activityQuery(PageDTO pageDTO);

    @Select("SELECT * FROM activity")
    List<Activity> getActivity();

    @Select("SELECT * FROM activity WHERE id = #{id}")
    Activity getById(Integer id);

    @Insert("INSERT INTO activity(id, name, score, goal ,type)" +
            " VALUES(#{id}, #{name}, #{score}, #{goal}, #{type})")
    void addActivity(Activity activity);

    @Delete("DELETE FROM activity WHERE id = #{id}")
    void deleteActivity(Integer id);

    @Update("UPDATE activity " +
            "SET id = #{id}, name = #{name}, score = #{score}, goal = #{goal}, type = #{type} WHERE id = #{id}")
    void updateActivity(Activity activity);

    @Select("SELECT id FROM activity WHERE type = #{type} AND goal = #{goal}")
    List<Integer> getByCondition(@Param("type") Integer type,@Param("goal")  Integer goal);






}
