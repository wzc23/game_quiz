package com.netease.game_quiz.controller.admin;


import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.service.admin.TeamService;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/quiz/admin/team")
public class TeamController {
    @Autowired
    private TeamService teamService;

    @GetMapping("/getlist")
    @ApiOperation("获取战队列表")
    public Result<PageResult> getTeamList(PageDTO pageDTO) {
        System.out.println("战队列表分页查询 " + pageDTO);
        PageResult pageResult = teamService.pageQuery(pageDTO);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id获取战队信息")
    public Result<Team> getById(@PathVariable Integer id) {
        System.out.println("根据id获取赛事信息 " + id);
        Team team = teamService.getById(id);
        return Result.success(team);
    }
}
