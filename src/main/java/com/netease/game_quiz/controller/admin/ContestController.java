package com.netease.game_quiz.controller.admin;


import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.ContestCommitDTO;
import com.netease.game_quiz.pojo.dto.ContestDTO;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.service.admin.ContestService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/quiz/admin/contest")
@Api(tags = "后台赛事管理")
public class ContestController {
    @Autowired
    private ContestService contestService;

    @GetMapping("/getlist")
    @ApiOperation("获取赛事列表")
    public String getcontestlisttest() {
        return "get contest list test";
    }
//    public Result<PageResult> getContestList(PageDTO pageDTO) {
//        System.out.println("赛事列表分页查询 " + pageDTO);
//        PageResult pageResult = contestService.pageQuery(pageDTO);
//        return Result.success(pageResult);
//    }

    @GetMapping("/{id}")
    @ApiOperation("根据id获取赛事信息")
    public Result<Contest> getById(@PathVariable Integer id) {
        System.out.println("根据id获取赛事信息 " + id);
        Contest contest = contestService.getById(id);
        return Result.success(contest);
    }

    @PostMapping("/add")
    @ApiOperation("新增赛事")
    public Result addContest(@RequestBody ContestDTO contestDTO) {
        log.info("新增赛事:{}",contestDTO);
        contestService.addContest(contestDTO);
        return Result.success();
    }

    @DeleteMapping("/{id}")
    @ApiOperation("删除赛事")
    public Result deleteContest(@PathVariable Integer id) {
        log.info("删除赛事:{}",id);
        contestService.deleteContest(id);
        return Result.success();
    }

    @PutMapping("/update")
    @ApiOperation("更新赛事")
    public Result updateContest(@RequestBody ContestDTO contestDTO) {
        log.info("更新赛事:{}",contestDTO);
        contestService.updateContest(contestDTO);
        return Result.success();
    }

    @PostMapping("/lock/{id}")
    @ApiOperation("锁定赛事")
    public Result lockContest(@PathVariable Integer id) {
        contestService.lockContest(id);
        return Result.success();
    }

    @PostMapping("/commit")
    @ApiOperation("提交赛事结果")
    public Result commitContest(@RequestBody ContestCommitDTO contestCommitDTO) {
        contestService.commitContest(contestCommitDTO);
        return Result.success();
    }

    @PostMapping("/up/{id}")
    @ApiOperation("置顶赛事")
    public Result upContest(@PathVariable Integer id) {
        contestService.upContest(id);
        return Result.success();
    }

    @PostMapping("/cancelup/{id}")
    @ApiOperation("取消置顶赛事")
    public Result cancelupContest(@PathVariable Integer id) {
        contestService.cancelupContest(id);
        return Result.success();
    }

}
