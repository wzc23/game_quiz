package com.netease.game_quiz.pojo.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.models.auth.In;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("竞猜记录实体类")
public class GuessRecord {

    private Integer id;

    @ApiModelProperty("下注的用户id")
    private Integer userId;

    @ApiModelProperty("下注的赛事id")
    private Integer contestId;

    @ApiModelProperty("下注的队伍id")
    private Integer teamId;

    @ApiModelProperty("下注的时间")
    private LocalDateTime time;

    @ApiModelProperty("积分变化情况")
    private Integer scoreChange;

    @ApiModelProperty("下注的积分数量")
    private Integer useScore;

    @ApiModelProperty("赛事的状态 0进行中 1已结束")
    private Integer status;

    @ApiModelProperty("创建时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Timestamp createTime;

    @ApiModelProperty("更新时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Timestamp updateTime;
}
