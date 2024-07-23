package com.netease.game_quiz.service.user;

import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.pojo.dto.UserContestDTO;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.repository.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserContestService {

    @Autowired
    private UserMapper userMapper;

    public void joinContest(UserContestDTO userContestDTO) {
        Integer userId = userContestDTO.getUserId();
        Integer score = userContestDTO.getScore();

        User user = userMapper.selectById(userId);
        if (score > user.getScore()) {
            throw new BaseException("下注积分不能超过当前积分");
        }

    }
}
