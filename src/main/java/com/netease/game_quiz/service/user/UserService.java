package com.netease.game_quiz.service.user;

import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.pojo.dto.UserContestDTO;
import com.netease.game_quiz.pojo.entity.GuessRecord;
import com.netease.game_quiz.pojo.entity.ScoreDetail;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.repository.mapper.GuessRecordMapper;
import com.netease.game_quiz.repository.mapper.ScoreDetailMapper;
import com.netease.game_quiz.repository.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private GuessRecordMapper guessRecordMapper;

    @Autowired
    private ScoreDetailMapper scoreDetailMapper;

    public void joinContest(UserContestDTO userContestDTO) {
        Integer userId = userContestDTO.getUserId();
        Integer useScore = userContestDTO.getUseScore();

        User user = userMapper.selectById(userId);

        // 判断用户是否已经参加过该竞猜
        List<Integer> contestIds = guessRecordMapper.selectContestIdsByUserId(userId);
        if (contestIds.contains(userContestDTO.getContestId())) {
            throw new BaseException("不能重复参加同一竞猜");
        }

        // 1. 更新用户表中用户的积分数量
        if (useScore > user.getScore()) {
            throw new BaseException("下注积分不能超过当前积分数量");
        }
        user.setScore(user.getScore() - useScore);
        userMapper.updateScoreById(userId, user.getScore());

        // 2. 往竞猜记录表中插入一条竞猜记录
        GuessRecord guessRecord = GuessRecord.builder()
                .userId(userId)
                .teamId(userContestDTO.getTeamId())
                .contestId(userContestDTO.getContestId())
                .useScore(useScore)  // 下注的积分数量
                .time(LocalDateTime.now())
                .scoreChange(-useScore)
                .build();
        guessRecordMapper.insert(guessRecord);

        // 3.往积分明细表中插入一条数据
        ScoreDetail scoreDetail = ScoreDetail.builder()
                .userId(userId)
                .source(2)
                .scoreChange(-useScore)
                .score(user.getScore() + useScore)
                .time(LocalDateTime.now())
                .build();
        scoreDetailMapper.insert(scoreDetail);

    }

    public List<GuessRecord> getGuessRecordList(Integer id) {
        return guessRecordMapper.selectByUserId(id);
    }
}
