package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.ContestDTO;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.repository.mapper.ContestMapper;
import org.springframework.beans.BeanUtils;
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

    public Contest getById(Integer id) {
        return contestMapper.getById(id);
    }

    public void addContest(ContestDTO contestDTO) {
        Contest contest = new Contest();

        BeanUtils.copyProperties(contestDTO, contest);
//          // A队投注数量
//    private Integer bettingA;
//
//    // B队投注数量
//    private Integer bettingB;
//
//    // 参与人数
//    private Integer number;
//
//    // 状态 0:未开始 1:进行中 2:已结束
//    private Integer status;
//
//    // 获胜者id
//    private Integer winnerId;

        contestMapper.addContest(contest);
    }

    public void deleteContest(Integer id) {
        contestMapper.deleteContest(id);
    }

    public void updateContest(ContestDTO contestDTO) {
        Contest contest = new Contest();

        BeanUtils.copyProperties(contestDTO, contest);


        contestMapper.updateContest(contest);
    }
}
