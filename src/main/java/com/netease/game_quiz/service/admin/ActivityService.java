package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.dto.ActivityDTO;
import com.netease.game_quiz.pojo.entity.Activity;
import com.netease.game_quiz.repository.mapper.ActivityMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ActivityService {

    @Autowired
    private ActivityMapper activityMapper;

    public PageResult ActivityQuery(PageDTO pageDTO) {
        PageHelper.startPage(pageDTO.getPage(), pageDTO.getPageSize());

        Page<Activity> page = activityMapper.activityQuery(pageDTO);

        long total = page.getTotal();
        List<Activity> records = page.getResult();

        return new PageResult(total, records);
    }

    public Activity getById(Integer id) {
        return activityMapper.getById(id);
    }

    public void addActivity(ActivityDTO activityDTO) {
        Activity activity = new Activity();

        BeanUtils.copyProperties(activityDTO, activity);
        activityMapper.addActivity(activity);
    }

    public void deleteActivity(Integer id) {
        activityMapper.deleteActivity(id);
    }

    public void updateActivity(ActivityDTO activityDTO) {
        Activity activity = new Activity();

        BeanUtils.copyProperties(activityDTO, activity);


        activityMapper.updateActivity(activity);
    }


}
