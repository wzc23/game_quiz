package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.ContestCommitDTO;
import com.netease.game_quiz.pojo.dto.ContestDTO;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.pojo.entity.GuessRecord;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.repository.mapper.ContestMapper;
import com.netease.game_quiz.repository.mapper.GuessRecordMapper;
import com.netease.game_quiz.repository.mapper.ScoreDetailMapper;
import com.netease.game_quiz.repository.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
public class ContestService {
    @Autowired
    private ContestMapper contestMapper;

    @Autowired
    private GuessRecordMapper guessRecordMapper;

    @Autowired
    private ScoreDetailMapper scoreDetailMapper;

    @Autowired
    private UserMapper userMapper;

    public PageResult pageQuery(PageDTO pageDTO) {
        PageHelper.startPage(pageDTO.getPage(), pageDTO.getPageSize());

        Page<Contest> page = contestMapper.pageQuery(pageDTO);
        long total = page.getTotal();
        List<Contest> records = page.getResult();

        return new PageResult(total, records);
    }

    public Contest getById(Integer id) {
        return contestMapper.getById(id);
    }

    public void addContest(ContestDTO contestDTO) {
        log.info("contestDTO:{}", contestDTO);
        Contest contest = new Contest();
        BeanUtils.copyProperties(contestDTO, contest);
        contestMapper.addContest(contest);
    }

    public void deleteContest(Integer id) {
        contestMapper.deleteContest(id);
    }

    public void updateContest(ContestDTO contestDTO) {
        Contest contest = new Contest();
        BeanUtils.copyProperties(contestDTO, contest);
        contestMapper.update(contest);
    }

    public void lockContest(Integer id) {
        Contest contest = Contest.builder()
                .id(id)
                .status(1)
                .build();
        contestMapper.update(contest);
    }

    public void commitContest(ContestCommitDTO contestCommitDTO) {
        Integer contestId = contestCommitDTO.getContestId();
        Integer winnerId = contestCommitDTO.getWinnerId();
        Contest contest = contestMapper.getById(contestId);
        Integer bettingA = contest.getBettingA();
        Integer bettingB = contest.getBettingB();
        Integer aId = contest.getAId();
        Integer bId = contest.getBId();

        // 1. 更新赛事表中的赛事状态，winnerId
        contest = Contest.builder()
                .id(contestId)
                .status(2)
                .winnerId(winnerId)
                .build();
        contestMapper.update(contest);

        // 2. 更新竞猜记录表中的数据
        List<GuessRecord> guessRecords = guessRecordMapper.getByContestId(contestId);
        for (GuessRecord guessRecord : guessRecords) {
            Integer teamId = guessRecord.getTeamId();
            Integer guessRecordId = guessRecord.getId();
            Integer userId = guessRecord.getUserId();

            guessRecord.setStatus(1);

            // 计算获胜者赢得的积分
            if (teamId.equals(winnerId)) {
                Integer betting = bettingA + bettingB;
                Integer winScore = 0;
                if (winnerId.equals(aId)) {
                     winScore = getWinScore(guessRecord.getUseScore(), bettingA, betting);
                } else if (winnerId.equals(bId)){
                     winScore = getWinScore(guessRecord.getUseScore(), bettingB, betting);
                }
                // 竞猜记录中的scoreChange是用户完成本场竞猜赚/输的豆子
                guessRecord.setScoreChange(winScore - guessRecord.getUseScore());

                // 3. 更新积分明细表
                User user = userMapper.selectById(userId);
                scoreDetailMapper.updateByUserId(userId, 2, winScore, LocalDateTime.now(), user.getScore());
                log.info("用户{}赢得的积分数量为{}", user, winScore);
                // 4. 更新用户积分
                userMapper.updateScore(userId, winScore);
            }
            guessRecordMapper.updateById(guessRecordId, guessRecord.getStatus(), guessRecord.getScoreChange());
        }
    }

    private Integer getWinScore(Integer useScore, Integer winnerScore, Integer totalScore) {
        return totalScore / winnerScore * useScore;
    }

    public void upContest(Integer id) {
        List<Contest> contests = contestMapper.selectByIsTop(1);
        if (!contests.isEmpty()) {
            throw new BaseException("已经置顶了一个赛事，请先取消置顶！");
        }
        Contest contest = Contest.builder()
                .id(id)
                .isTop(1)
                .build();
        contestMapper.update(contest);
    }

    public void cancelupContest(Integer id) {
        Contest contest = Contest.builder()
                .id(id)
                .isTop(0)
                .build();
        contestMapper.update(contest);
    }
}
