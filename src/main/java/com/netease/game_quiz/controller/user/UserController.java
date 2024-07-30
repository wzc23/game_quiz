package com.netease.game_quiz.controller.user;

import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.UserContestDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.pojo.entity.GuessRecord;
import com.netease.game_quiz.pojo.entity.ScoreDetail;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.pojo.vo.GuessRecordVO;
import com.netease.game_quiz.pojo.vo.UserContestVO;
import com.netease.game_quiz.repository.mapper.TeamMapper;
import com.netease.game_quiz.service.admin.UserDetailService;
import com.netease.game_quiz.service.user.UserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

// 新建应用
@RestController
@RequestMapping("/api/quiz/user")
@Api(tags = "用户相关接口")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserDetailService userDetailService;

    @GetMapping("/myscore/{id}")
    @ApiOperation("获取当前用户积分")
    public Result<Integer> getMyScore(@PathVariable("id") Integer id) {
        return Result.success(userService.getMyScore(id));
    }

    @GetMapping("/contest/getlist")
    @ApiOperation("用户端获取竞猜列表")
    public Result<List<UserContestVO>> getUserContestList() {
        List<UserContestVO> userContestVOList = userService.getUserContestList();

        return Result.success(userContestVOList);
    }

    @PostMapping("/contest/join")
    @ApiOperation("用户参加竞猜")
    public Result joinContest(@RequestBody UserContestDTO userContestDTO) {
        userService.joinContest(userContestDTO);
        return Result.success();
    }

    @GetMapping("/score/{id}")
    @ApiOperation("获取当前用户积分明细")
    public Result<List<ScoreDetail>> getScoreDetail(@PathVariable("id") Integer id) {
        return Result.success(userDetailService.getScoreDetail(id));
    }

    @GetMapping("/record/getlist/{id}")
    @ApiOperation("获取竞猜记录")
    public Result<List<GuessRecordVO>> getGuessRecordList(@PathVariable("id") Integer id) {
        return Result.success(userService.getGuessRecordList(id));
    }
}
