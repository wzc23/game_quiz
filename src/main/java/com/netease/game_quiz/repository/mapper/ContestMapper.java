package com.netease.game_quiz.repository.mapper;

import com.github.pagehelper.Page;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface ContestMapper {
//    @Select("SELECT * FROM contest")
    Page<Contest> pageQuery(PageDTO pageDTO);

    @Select("SELECT * FROM contest WHERE id = #{id}")
    Contest getById(Integer id);

    @Insert("INSERT INTO contest(name, schedule, display, note, a_id, b_id, begin_time, end_time)" +
            " VALUES(#{name}, #{schedule}, #{display}, #{note}, #{aId}, #{bId}, #{beginTime}, #{endTime})")
    void addContest(Contest contest);

    @Delete("DELETE FROM contest WHERE id = #{id}")
    void deleteContest(Integer id);

    @Update("UPDATE contest " +
            "SET name = #{name}, schedule = #{schedule}, display = #{display}, note = #{note}, a_id = #{aId}," +
            "b_id = #{bId}, begin_time = #{beginTime}, end_time = #{endTime} WHERE id = #{id}")
    void updateContest(Contest contest);

    @Update("UPDATE contest SET status = #{status} WHERE id = #{id}")
    void updateContestStatusById(@Param("status") int status, @Param("id") Integer id);

    void update(Contest contest);

    @Select("SELECT * FROM contest WHERE is_top = #{isTop}")
    List<Contest> selectByIsTop(Integer isTop);

    @Select("SELECT * FROM contest WHERE display = 1 ORDER BY is_top DESC, begin_time")
    List<Contest> selectDisplayContestList();
}
