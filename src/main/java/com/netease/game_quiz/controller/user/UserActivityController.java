package com.netease.game_quiz.controller.user;


import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.ActivityRewardDTO;
import com.netease.game_quiz.pojo.dto.ActivityStatusDTO;
import com.netease.game_quiz.pojo.dto.UserContestDTO;
import com.netease.game_quiz.service.user.UserActivityService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/quiz/user/activity")
@Api(tags = "用户端活动模块")
public class UserActivityController {
    @Autowired
    private UserActivityService userActivityService;

    @GetMapping("/get/{id}")
    @ApiOperation("获取活动列表")
    public Result<List<ActivityStatusDTO>> getRule(@PathVariable("id") Integer id) {
        System.out.println("活动列表");
        List<ActivityStatusDTO> activitylist = userActivityService.getActivitylist(id);
        return Result.success(activitylist);
    }

    @PostMapping("/reward")
    @ApiOperation("用户领取活动奖励")
    public Result claimRewards(@RequestBody ActivityRewardDTO activityRewardDTO) {
        userActivityService.claimRewards(activityRewardDTO);
        return Result.success();
    }


}

