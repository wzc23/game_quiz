package com.netease.game_quiz.repository.mapper;

import com.github.pagehelper.Page;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Odds;
import com.netease.game_quiz.pojo.entity.Team;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface OddsMapper {
    Page<Odds> pageQuery(PageDTO pageDTO);

    @Insert("INSERT INTO odds(mode, description)" +
            " VALUES(#{mode},#{description})")
    void addOdds(Odds odds);


}
