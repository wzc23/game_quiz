package com.netease.game_quiz.controller.user;

import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.UserContestDTO;
import com.netease.game_quiz.service.user.UserContestService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// 新建应用
@RestController
@RequestMapping("/api/quiz/user/contest")
@Api(tags = "用户竞猜相关接口")
public class UserContestController {

    @Autowired
    private UserContestService userContestService;

    @PostMapping("/join")
    @ApiOperation("用户参加竞猜")
    public Result joinContest(@RequestBody UserContestDTO userContestDTO) {
        userContestService.joinContest(userContestDTO);
        return Result.success();
    }
}
