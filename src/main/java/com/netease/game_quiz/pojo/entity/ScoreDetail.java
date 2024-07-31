package com.netease.game_quiz.pojo.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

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
@ApiModel("积分明细实体类")
public class ScoreDetail {
    private Integer id;

    @ApiModelProperty("用户id")
    private Integer userId;

    @ApiModelProperty("赛事id")
    private Integer contestId;

    @ApiModelProperty("积分溯源 0登录 1每日活动 2竞猜")
    private Integer source;

    @ApiModelProperty("变更前积分")
    private Integer score;

    @ApiModelProperty("积分变更")
    private Integer scoreChange;

    @ApiModelProperty("变更时间")
    private LocalDateTime time;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Timestamp createTime;

    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Timestamp updateTime;
}
