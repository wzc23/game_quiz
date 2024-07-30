package com.netease.game_quiz.pojo.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ApiModel("用户赛事返回结果类")
public class UserContestVO {
    private Integer id;

    private String name;

    // 比赛开始时间
    private LocalDateTime beginTime;

    // 比赛结束时间
    private LocalDateTime endTime;

    // 赛程
    @ApiModelProperty("赛程 AAvsBB")
    private String schedule;

    // 是否展现
    private Integer display;

    // 备注
    private String note;

    // A队投注数量
    @ApiModelProperty("A队投注数量")
    private Integer bettingA;

    // B队投注数量
    @ApiModelProperty("B队投注数量")
    private Integer bettingB;

    // 参与人数
    private Integer totalNumber;

    // 状态 0:未开始 1:进行中 2:已结束
    @ApiModelProperty("状态 0:未开始 1:进行中 2:已结束")
    private Integer status;

    // 获胜者id
    @ApiModelProperty("获胜者id")
    private Integer winnerId;

    // A队id
    private Integer aId;

    private String aName;

    // B队名称
    private String bName;

    // B队id
    private Integer bId;

    private String aLogo;

    private String bLogo;

    @ApiModelProperty("是否置顶")
    private Integer isTop;

}

