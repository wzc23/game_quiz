package com.netease.game_quiz.pojo.vo;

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
@ApiModel("竞猜记录返回结果类")
public class GuessRecordVO {
    private Integer id;

    @ApiModelProperty("下注的时间")
    private LocalDateTime time;

    private String aName;

    private String bName;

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
