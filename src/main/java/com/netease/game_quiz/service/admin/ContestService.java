package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.ContestCommitDTO;
import com.netease.game_quiz.pojo.dto.ContestDTO;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.*;
import com.netease.game_quiz.repository.mapper.ContestMapper;
import com.netease.game_quiz.repository.mapper.GuessRecordMapper;
import com.netease.game_quiz.repository.mapper.ScoreDetailMapper;
import com.netease.game_quiz.repository.mapper.UserActivityMapper;
import com.netease.game_quiz.repository.mapper.ActivityMapper;
import com.netease.game_quiz.repository.mapper.UserMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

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

    @Autowired
    private UserActivityMapper userActivityMapper;

    @Autowired
    private ActivityMapper activityMapper;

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
        if (contestDTO.getBeginTime().isAfter(contestDTO.getEndTime())) {
            throw new BaseException("结束时间不能早于开始时间！");
        } else if (contestDTO.getAId().equals(contestDTO.getBId())) {
            throw new BaseException("两支队伍不能相同！");
        }
        Contest contest = new Contest();
        BeanUtils.copyProperties(contestDTO, contest);
        contestMapper.addContest(contest);
    }

    public void deleteContest(Integer id) {
        Contest contest = contestMapper.getById(id);
        if (contest.getStatus().equals(2)) {
            throw new BaseException("该赛事已结束，不能删除！");
        }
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

        if (contest.getStatus().equals(0)) {
            throw new BaseException("请先锁定奖池再提交！");
        }
        if (contest.getStatus().equals(2)) {
            throw new BaseException("该赛事已结束，不能重复提交！");
        }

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
                } else if (winnerId.equals(bId)) {
                     winScore = getWinScore(guessRecord.getUseScore(), bettingB, betting);
                }
                // 竞猜记录中的scoreChange是用户完成本场竞猜赚/输的豆子
                guessRecord.setScoreChange(winScore - guessRecord.getUseScore());

                // 3. 往积分明细表中插入数据
                User user = userMapper.selectById(userId);
//                scoreDetailMapper.updateByUserIdandContestId(userId, contestId, 2, winScore, LocalDateTime.now(), user.getScore());
                ScoreDetail socreDetail = ScoreDetail.builder()
                        .userId(userId)
                        .contestId(contestId)
                        .score(user.getScore())
                        .source(2)
                        .scoreChange(winScore)
                        .time(LocalDateTime.now())
                        .build();
                scoreDetailMapper.insert(socreDetail);
                log.info("用户{}赢得的积分数量为{}", user, winScore);

                // 4. 更新用户积分
                userMapper.updateScore(userId, winScore);
                // 5.更新活动完成情况
                List<GuessRecord> userGuessRecords = guessRecordMapper.selectByUserId(userId);
                int winCnt = 0;
                for (GuessRecord userGuessRecord : userGuessRecords )
                {
                    if(userGuessRecord.getScoreChange()>=0)
                    {
                        winCnt++;
                    }
                }
                List<Integer> activityIds = activityMapper.getByCondition(3,winCnt);
                if(activityIds.size()>0)
                {
                    Integer activityId = activityIds.get(0);
                    List<UserActivity> userActivities = userActivityMapper.selectByUserandActivity(userId,activityId);
                    // 获取今天的开始和结束时间
                    LocalDate today = LocalDate.now();
                    Date todayStart = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
                    Date todayEnd = Date.from(today.atTime(23, 59, 59, 999_999_999).atZone(ZoneId.systemDefault()).toInstant());
                    // 筛选出创建时间在今天的记录
                    List<UserActivity> todayActivities =userActivities.stream()
                            .filter(activity -> activity.getCreateTime().after(todayStart) && activity.getCreateTime().before(todayEnd))
                            .collect(Collectors.toList());
                    System.out.println("todayActivities:" + todayActivities);
                    if(todayActivities.isEmpty())
                    {
                        System.out.println("今天还没有参加活动，插入一条记录");
                        userActivityMapper.insertRecord(userId,activityId);
                    }
                }


            }
            guessRecordMapper.updateById(guessRecordId, guessRecord.getStatus(), guessRecord.getScoreChange());
        }
    }

    private Integer getWinScore(Integer useScore, Integer winnerScore, Integer totalScore) {
        System.out.println("useScore:" + useScore);
        System.out.println("winnerScore:" + winnerScore);
        System.out.println("totalScore:" + totalScore);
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
