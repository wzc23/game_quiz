package com.netease.game_quiz.pojo.dto;

import lombok.Data;

@Data
public class ActivityDTO {
    private Integer id;

    private String name;

    //活动奖励积分
    private Integer score;

    //任务目标次数
    private Integer goal;

    //活动类型，签到1，分享2，竞猜3
    private Integer type;
}
