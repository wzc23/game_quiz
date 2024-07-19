package com.netease.game_quiz.repository.mapper;

import com.github.pagehelper.Page;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface ContestMapper {
//    @Select("SELECT * FROM contest")
    Page<Contest> pageQuery(PageDTO pageDTO);
}
