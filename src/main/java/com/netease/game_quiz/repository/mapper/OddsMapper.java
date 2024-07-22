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
            " VALUES(1,'竞猜正确队伍获得积分（总积分/竞猜正确队伍积分）*投入积分')")
    void addOdds();


}
