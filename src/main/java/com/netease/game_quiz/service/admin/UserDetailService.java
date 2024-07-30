package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.pojo.entity.ScoreDetail;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.repository.mapper.UserDetailMapper;
import com.netease.game_quiz.repository.mapper.UserMapper;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailService {

    @Autowired
    private UserDetailMapper userDetailMapper;
    @Autowired
    private UserMapper userMapper;

    public PageResult pageQuery(PageDTO pageDTO) {
        PageHelper.startPage(pageDTO.getPage(), pageDTO.getPageSize());

        Page<User> page = userDetailMapper.pageQuery(pageDTO);

        long total = page.getTotal();
        List<User> records = page.getResult();

        return new PageResult(total, records);
    }

    public void deleteUser(Integer id) {
        userDetailMapper.deleteUser(id);
    }

    public void addUser(User user) {
        userMapper.insert(user);
    }

    @ApiOperation("管理端-获取用户积分明细")
    public List<ScoreDetail> getScoreDetail(Integer id) {
       return userDetailMapper.getScoreDetail(id);
    }
}
