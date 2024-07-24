package com.netease.game_quiz.repository.mapper;

import com.github.pagehelper.Page;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.pojo.entity.Odds;
import com.netease.game_quiz.pojo.entity.Team;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ActivityMapper {

    @Select("SELECT * FROM activity")
    Page<Activity> activityQuery(PageDTO pageDTO);

    @Insert("INSERT INTO activity(id, name, score, goal ,type)" +
            " VALUES(#{id}, #{name}, #{score}, #{goal}, #{type})")
    void addActivity(Activity activity);


}
