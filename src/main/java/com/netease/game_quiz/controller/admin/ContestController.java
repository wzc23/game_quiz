package com.netease.game_quiz.controller.admin;


import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.service.admin.ContestService;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController("/api/quiz/admin/contest")
public class ContestController {
    @Autowired
    private ContestService contestService;

    @GetMapping("/getlist")
    @ApiOperation("获取赛事列表")
    public Result<PageResult> getContestList(PageDTO pageDTO) {
        System.out.println("赛事列表分页查询 " + pageDTO);
        PageResult pageResult = contestService.pageQuery(pageDTO);
        return Result.success(pageResult);
    }
}
