package com.netease.game_quiz.service.user;

import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.pojo.dto.ActivityStatusDTO;
import com.netease.game_quiz.pojo.dto.ActivityRewardDTO;
import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.pojo.entity.ScoreDetail;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.pojo.entity.UserActivity;
import com.netease.game_quiz.repository.mapper.ActivityMapper;
import com.netease.game_quiz.repository.mapper.ScoreDetailMapper;
import com.netease.game_quiz.repository.mapper.UserActivityMapper;
import com.netease.game_quiz.repository.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;
import java.util.HashMap;

@Service
public class UserActivityService {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ActivityMapper activityMapper;

    @Autowired
    private UserActivityMapper userActivityMapper;

    @Autowired
    private ScoreDetailMapper scoreDetailMapper;

    public List<ActivityStatusDTO> getActivitylist(Integer userId) {
        List<UserActivity> userActivities = userActivityMapper.selectByUserId(userId);
        List<Activity> activities = userActivityMapper.activityQuery();
        List<ActivityStatusDTO> activityStatusDTOs = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        // 获取今天的开始和结束时间
        LocalDate today = LocalDate.now();
        Date todayStart = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date todayEnd = Date.from(today.atTime(23, 59, 59, 999_999_999).atZone(ZoneId.systemDefault()).toInstant());

        List<UserActivity> todayActivities =userActivities.stream()
                .filter(activity -> activity.getCreateTime().after(todayStart) && activity.getCreateTime().before(todayEnd))
                .collect(Collectors.toList());
        for (UserActivity userActivity: todayActivities)
        {
            map.put(userActivity.getActivityId(),userActivity.getReward());
        }
        for (Activity activity:activities)
        {
            Integer id = activity.getId();
            String name = activity.getName();
            Integer score = activity.getScore();
            Integer goal = activity.getGoal();
            Integer type = activity.getType();
            Integer status=0;
            if(map.containsKey(id))
                status=map.get(id);
            ActivityStatusDTO activityStatusDTO = new ActivityStatusDTO(id,name,score,goal,type,status);
            activityStatusDTOs.add(activityStatusDTO);
        }
        return activityStatusDTOs;
    }

    public void claimRewards(ActivityRewardDTO activityRewardDTO)
    {
        Integer userId = activityRewardDTO.getUserId();
        Integer activityId = activityRewardDTO.getActivityId();

        List<UserActivity> userActivities = userActivityMapper.selectByUserandActivity(userId,activityId);
        // 获取今天的开始和结束时间
        LocalDate today = LocalDate.now();
        Date todayStart = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
        Date todayEnd = Date.from(today.atTime(23, 59, 59, 999_999_999).atZone(ZoneId.systemDefault()).toInstant());

        // 筛选出创建时间在今天的记录
        List<UserActivity> todayActivities =userActivities.stream()
                .filter(activity -> activity.getCreateTime().after(todayStart) && activity.getCreateTime().before(todayEnd))
                .collect(Collectors.toList());

        if(todayActivities.isEmpty())
        {
            throw new BaseException("任务未完成");
        }
        if(todayActivities.get(0).getReward()==2)
        {
            throw new BaseException("奖励已领取");
        }

        User user = userMapper.selectById(userId);
        Activity activity=activityMapper.getById(activityId);

        user.setScore(user.getScore() + activity.getScore());
        userMapper.updateScoreById(userId, user.getScore());

        // 领取奖励后往积分明细表中插入数据
        ScoreDetail scoreDetail = ScoreDetail.builder()
                .userId(userId)
                .contestId(-1)
                .score(user.getScore())
                .scoreChange(activity.getScore())
                .time(LocalDateTime.now())
                .build();
        // activity type：1登录
        if (activity.getType().equals(1)) {
            scoreDetail.setSource(0);  // 0登录 1每日活动
        } else {
            scoreDetail.setSource(1);
        }
        scoreDetailMapper.insert(scoreDetail);

        userActivityMapper.claimRewards(userId,activityId);

    }
}
