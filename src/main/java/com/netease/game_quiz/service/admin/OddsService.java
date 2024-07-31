package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.dto.OddsDTO;
import com.netease.game_quiz.pojo.entity.Odds;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.repository.mapper.OddsMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OddsService {

    @Autowired
    private OddsMapper oddsMapper;

    public PageResult pageQuery(PageDTO pageDTO) {
        PageHelper.startPage(pageDTO.getPage(), pageDTO.getPageSize());

        Page<Odds> page = oddsMapper.pageQuery(pageDTO);

        long total = page.getTotal();
        List<Odds> records = page.getResult();

        return new PageResult(total, records);
    }

    public void addOdds(OddsDTO oddsDTO) {
        Odds odds = new Odds();

        BeanUtils.copyProperties(oddsDTO, odds);
        oddsMapper.addOdds(odds);
    }



}
