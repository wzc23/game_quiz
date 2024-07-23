package com.netease.game_quiz.pojo.entity;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户实体类")
public class User {
    private Integer id;

    // 昵称
    @ApiModelProperty("昵称")
    private String name;

    // 状态，0离线 1在线
    @ApiModelProperty("状态，0离线 1在线")
    private Integer online;

    //  竞猜币（积分）数量
    @ApiModelProperty("竞猜币（积分）数量")
    private Integer score;

    // 微信用户标识
    @ApiModelProperty("微信用户标识")
    private String openid;

    // 头像
    @ApiModelProperty("头像")
    private String avatar;
}
