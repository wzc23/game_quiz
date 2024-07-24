package com.netease.game_quiz.service.user;

import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.pojo.dto.UserContestDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.pojo.entity.GuessRecord;
import com.netease.game_quiz.pojo.entity.ScoreDetail;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.repository.mapper.ContestMapper;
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

    @Autowired
    private ContestMapper contestMapper;

    public void joinContest(UserContestDTO userContestDTO) {
        Integer userId = userContestDTO.getUserId();
        Integer useScore = userContestDTO.getUseScore();
        Integer contestId = userContestDTO.getContestId();
        Integer teamId = userContestDTO.getTeamId();

        Contest contest = contestMapper.getById(contestId);
        User user = userMapper.selectById(userId);

        if (contest.getStatus() != 0) {
            throw new BaseException("比赛开始后不能进行投注！");
        }

        // 判断用户是否已经参加过该竞猜
        List<Integer> contestIds = guessRecordMapper.selectContestIdsByUserId(userId);
        if (contestIds.contains(contestId)) {
            throw new BaseException("不能重复参加同一竞猜！");
        }

        // 1. 更新用户表中用户的积分数量，
        if (useScore > user.getScore()) {
            throw new BaseException("下注积分不能超过当前积分数量");
        }
        user.setScore(user.getScore() - useScore);
        userMapper.updateScoreById(userId, user.getScore());

        // 更新赛事表中的number及betting
        contest.setTotalNumber(contest.getTotalNumber() + 1);
        if (contest.getAId().equals(teamId) ) {
            contest.setBettingA(contest.getBettingA() + useScore);
        } else if (contest.getBId().equals(teamId) ) {
            contest.setBettingB(contest.getBettingB() + useScore);
        }
        contestMapper.update(contest);

        // 2. 往竞猜记录表中插入一条竞猜记录
        GuessRecord guessRecord = GuessRecord.builder()
                .userId(userId)
                .teamId(teamId)
                .contestId(contestId)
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
