package com.netease.game_quiz.controller.admin;


import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.dto.ActivityDTO;
import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.service.admin.ActivityService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/quiz/admin/activity")
@Api(tags = "后台活动管理")
public class ActivityController {
    @Autowired
    private ActivityService activityService;

    @GetMapping("/getlist")
    @ApiOperation("获取活动列表")
    public Result<PageResult> getTeamList(PageDTO pageDTO) {
        System.out.println("战队列表分页查询 " + pageDTO);
        PageResult pageResult = activityService.ActivityQuery(pageDTO);
        return Result.success(pageResult);
    }

    @GetMapping("/{id}")
    @ApiOperation("根据id获取活动信息")
    public Result<Activity> getById(@PathVariable Integer id) {
        System.out.println("根据id获取活动信息 " + id);
        Activity activity = activityService.getById(id);
        return Result.success(activity);
    }

    @PostMapping("/add")
    @ApiOperation("新增活动")
    public Result addActivity(@RequestBody ActivityDTO activityDTO) {
        log.info("新增活动:{}",activityDTO);
        activityService.addActivity(activityDTO);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除活动")
    public Result deleteActivity(@PathVariable Integer id) {
        log.info("删除活动:{}",id);
        activityService.deleteActivity(id);
        return Result.success();
    }

    @PutMapping("/update")
    @ApiOperation("更新活动")
    public Result updateActivity(@RequestBody ActivityDTO activityDTO) {
        log.info("更新战队:{}",activityDTO);
        activityService.updateActivity(activityDTO);
        return Result.success();
    }




}
