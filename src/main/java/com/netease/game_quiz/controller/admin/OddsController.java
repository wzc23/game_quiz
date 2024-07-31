package com.netease.game_quiz.controller.admin;


import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.dto.OddsDTO;
import com.netease.game_quiz.pojo.dto.TeamDTO;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.service.admin.OddsService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/quiz/admin/odd")
@Api(tags = "后台赔率配置")
public class OddsController {
    @Autowired
    private OddsService oddsService;

    @GetMapping("/getlist")
    @ApiOperation("获取赔率列表")
    public Result<PageResult> getOddsList(PageDTO pageDTO) {
        System.out.println("战队列表分页查询 " + pageDTO);
        PageResult pageResult = oddsService.pageQuery(pageDTO);
        return Result.success(pageResult);
    }

    @PostMapping("/add")
    @ApiOperation("新增赔率")
    public Result addOdds(OddsDTO  oddsDTO) {
        log.info("新增赔率:{}",oddsDTO);
        oddsService.addOdds(oddsDTO);
        return Result.success();
    }


}
