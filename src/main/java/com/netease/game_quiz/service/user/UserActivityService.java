package com.netease.game_quiz.service.user;

import com.netease.game_quiz.pojo.dto.ActivityStatusDTO;
import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.pojo.entity.UserActivity;
import com.netease.game_quiz.repository.mapper.UserActivityMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

@Service
public class UserActivityService {

    @Autowired
    private UserActivityMapper userActivityMapper;

    public List<ActivityStatusDTO> getActivitylist(Integer userId) {
        List<UserActivity> userActivities = userActivityMapper.selectByUserId(userId);
        List<Activity> activities = userActivityMapper.activityQuery();
        List<ActivityStatusDTO> activityStatusDTOs = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        for (UserActivity userActivity: userActivities)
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
}
