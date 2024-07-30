package com.netease.game_quiz.controller.admin;

import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.ScoreDetail;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.service.admin.UserDetailService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/quiz/admin/user")
@Api(tags = "后台管理-用户管理")
public class UserDetailController {
    @Autowired
    private UserDetailService userDetailService;

    @GetMapping("/getlist")
    @ApiOperation("获取用户列表")
    public Result<PageResult> getUserList(PageDTO pageDTO) {
        System.out.println("用户分页查询 " + pageDTO);
        PageResult pageResult = userDetailService.pageQuery(pageDTO);
        return Result.success(pageResult);
    }

    @DeleteMapping("/{id}")
    @ApiOperation("根据id删除用户")
    public Result deleteUser(@PathVariable Integer id) {
        userDetailService.deleteUser(id);
        return Result.success();
    }

    @PostMapping("/add")
    @ApiOperation("新增用户")
    public Result addUser(@RequestBody User user) {
        userDetailService.addUser(user);
        return Result.success();
    }

    @GetMapping("/score/detail/{id}")
    @ApiOperation("获取用户积分明细")
    public Result<List<ScoreDetail>> getScoreDetail(@PathVariable Integer id) {
        return Result.success(userDetailService.getScoreDetail(id));
    }
}
