package com.netease.game_quiz.service.user;

import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.pojo.dto.UserContestDTO;
import com.netease.game_quiz.pojo.entity.*;
import com.netease.game_quiz.pojo.vo.GuessRecordVO;
import com.netease.game_quiz.pojo.vo.UserContestVO;
import com.netease.game_quiz.repository.mapper.*;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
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

    @Autowired
    private TeamMapper teamMapper;

    public List<UserContestVO> getUserContestList() {
        List<Contest> contestList = contestMapper.selectDisplayContestList();
        List<UserContestVO> userContestVOList = new ArrayList<>();

        for (Contest contest : contestList) {
            UserContestVO userContestVO = new UserContestVO();
            BeanUtils.copyProperties(contest, userContestVO);
            Team teamA = teamMapper.getById(contest.getAId());
            Team teamB = teamMapper.getById(contest.getBId());
            if (teamA == null || teamB == null) {
                throw new BaseException("该赛事关联的队伍不存在！");
            }
            userContestVO.setAName(teamA.getName());
            userContestVO.setBName(teamB.getName());
            userContestVO.setALogo(teamA.getLogoPath());
            userContestVO.setBLogo(teamB.getLogoPath());
            userContestVOList.add(userContestVO);
        }

        return userContestVOList;
    }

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
        } else if (useScore <= 0) {
            throw new BaseException("下注积分必须大于0");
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
                .contestId(contestId)
                .source(2)
                .scoreChange(-useScore)
                .score(user.getScore() + useScore)
                .time(LocalDateTime.now())
                .build();
        scoreDetailMapper.insert(scoreDetail);

    }

    public List<GuessRecordVO> getGuessRecordList(Integer id) {
        List<GuessRecord> guessRecordList = guessRecordMapper.selectByUserId(id);
        List<GuessRecordVO> guessRecordVOList = new ArrayList<>();

        for (GuessRecord guessRecord : guessRecordList) {
            GuessRecordVO guessRecordVO = new GuessRecordVO();
            BeanUtils.copyProperties(guessRecord, guessRecordVO);
            Contest contest = contestMapper.getById(guessRecord.getContestId());
            if (contest == null) {
                continue;
            }
            Team teamA = teamMapper.getById(contest.getAId());
            Team teamB = teamMapper.getById(contest.getBId());
            if (teamA == null || teamB == null) {
                throw new BaseException("该赛事关联的队伍不存在！");
            }
            guessRecordVO.setAName(teamA.getName());
            guessRecordVO.setBName(teamB.getName());
            guessRecordVOList.add(guessRecordVO);
        }

        return guessRecordVOList;
    }

    public Integer getMyScore(Integer id) {
        return userMapper.selectById(id).getScore();
    }
}
