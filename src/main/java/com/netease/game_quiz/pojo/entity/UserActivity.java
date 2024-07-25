package com.netease.game_quiz.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserActivity {
    private Integer activityId;

    //活动奖励积分
    private Integer userId;

    //是否领取奖励，1未领取，2已领取
    private Integer reward;
}

