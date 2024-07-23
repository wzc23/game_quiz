package com.netease.game_quiz.controller.user;


import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.service.user.UserRuleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/quiz/user/rule")
@Api(tags = "用户端活动规则")
public class UserRuleController {
    @Autowired
    private UserRuleService userRuleService;

    @GetMapping("/get")
    @ApiOperation("获取规则")
    public Result<String> getRule() {
        System.out.println("规则预览");
        String rule = userRuleService.getRule();
        return Result.success(rule);
    }


}
