package com.netease.game_quiz.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.Data;

@Data
public class UserContestDTO {
    // 用户id
    @ApiModelProperty(value = "用户id")
    private Integer userId;

    // 参加的赛事id
    @ApiModelProperty(value = "参加的赛事id")
    private Integer contestId;

    // 下注的积分数量
    @ApiModelProperty(value = "下注的积分数量")
    private Integer useScore;

    // 下注的战队Id
    @ApiModelProperty(value = "下注的战队Id")
    private Integer teamId;
}
