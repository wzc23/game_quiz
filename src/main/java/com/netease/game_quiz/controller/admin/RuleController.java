package com.netease.game_quiz.controller.admin;


import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.dto.TeamDTO;
import com.netease.game_quiz.service.admin.RuleService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/quiz/admin/rule")
@Api(tags = "后台活动规则管理")
public class RuleController {
    @Autowired
    private RuleService ruleService;

    @GetMapping("/get")
    @ApiOperation("获取规则")
    public Result<String> getRule() {
        System.out.println("规则预览");
        String rule = ruleService.getRule();
        return Result.success(rule);
    }

    @PutMapping("/update")
    @ApiOperation("编辑规则")
    public Result<String> updateRule(@RequestBody String rule) {
        log.info("编辑规则:{}",rule);
        ruleService.updateRule(rule);
        return Result.success();
    }



}
