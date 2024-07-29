package com.netease.game_quiz.controller.admin;


import com.netease.game_quiz.common.properties.NosProperties;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.common.utils.Nos;
import com.netease.game_quiz.pojo.dto.ContestDTO;
import com.netease.game_quiz.pojo.dto.TeamDTO;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.service.admin.TeamService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/quiz/admin/team")
@Api(tags = "后台战队管理")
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
        System.out.println("根据id获取战队信息 " + id);
        Team team = teamService.getById(id);
        return Result.success(team);
    }

    @PostMapping("/add")
    @ApiOperation("新增战队")
    public Result addTeam(@RequestBody TeamDTO teamDTO) {
        log.info("新增战队:{}",teamDTO);
        teamService.addTeam(teamDTO);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除战队")
    public Result deleteTeam(@PathVariable Integer id) {
        log.info("删除战队:{}",id);
        teamService.deleteTeam(id);
        return Result.success();
    }

    @PutMapping("/update")
    @ApiOperation("更新战队")
    public Result updateTeam(@RequestBody TeamDTO teamDTO) {
        log.info("更新战队:{}",teamDTO);
        teamService.updateTeam(teamDTO);
        return Result.success();
    }

    @PostMapping("/upload/{id}")
    public Result<String> uploadTeamLogo(@PathVariable("id") Integer id,MultipartFile image) {
        String url = teamService.uploadTeamLogo(id, image);
        log.info("上传成功，url:{}",url);
        return Result.success(url);
    }

}
