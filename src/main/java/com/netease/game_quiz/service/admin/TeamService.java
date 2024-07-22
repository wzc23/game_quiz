package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.ContestDTO;
import com.netease.game_quiz.pojo.dto.TeamDTO;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.repository.mapper.TeamMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TeamService {

    @Autowired
    private TeamMapper teamMapper;

    public PageResult pageQuery(PageDTO pageDTO) {
        PageHelper.startPage(pageDTO.getPage(), pageDTO.getPageSize());

        Page<Team> page = teamMapper.pageQuery(pageDTO);

        long total = page.getTotal();
        List<Team> records = page.getResult();

        return new PageResult(total, records);
    }

    public Team getById(Integer id) {
        return teamMapper.getById(id);
    }

    public void addTeam(TeamDTO teamDTO) {
        Team team = new Team();

        BeanUtils.copyProperties(teamDTO, team);
        teamMapper.addTeam(team);
    }

    public void deleteTeam(Integer id) {
        teamMapper.deleteTeam(id);
    }
    public void updateTeam(TeamDTO teamDTO) {
        Team team = new Team();

        BeanUtils.copyProperties(teamDTO, team);


        teamMapper.updateTeam(team);
    }


}
