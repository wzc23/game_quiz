package com.netease.game_quiz.pojo.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ActivityStatusDTO {
    private Integer id;

    private String name;

    //活动奖励积分
    private Integer score;

    //任务目标次数
    private Integer goal;

    //活动类型，签到1，分享2，竞猜3
    private Integer type;

    //用户活动完成状态，未完成0，已完成未领奖1，已领奖2
    private Integer status;
}
