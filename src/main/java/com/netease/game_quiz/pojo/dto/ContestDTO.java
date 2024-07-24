package com.netease.game_quiz.pojo.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
public class ContestDTO {

    private Integer id;

    private String name;

    // 比赛开始时间
    private LocalDateTime beginTime;

    // 比赛结束时间
    private LocalDateTime endTime;

    // 赛程
    @ApiModelProperty("赛程 AA vs BB")
    private String schedule;

    // 是否展现
    @ApiModelProperty("是否展现 0-不展现 1-展现")
    private Integer display;

    // 备注
    @ApiModelProperty("备注")
    private String note;

    // A队id
    private Integer aId;

    // B队id
    private Integer bId;
}
