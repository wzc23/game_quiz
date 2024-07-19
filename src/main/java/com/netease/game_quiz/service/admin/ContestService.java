package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.repository.mapper.ContestMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContestService {
    @Autowired
    private ContestMapper contestMapper;

    public PageResult pageQuery(PageDTO pageDTO) {
        PageHelper.startPage(pageDTO.getPage(), pageDTO.getPageSize());

        Page<Contest> page = contestMapper.pageQuery(pageDTO);

        long total = page.getTotal();
        List<Contest> records = page.getResult();

        return new PageResult(total, records);
    }
}
