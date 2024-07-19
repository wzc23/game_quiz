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
@ApiModel(description = "用户实体类")
public class User {
    private Integer id;

    @ApiModelProperty(value = "用户名", required = true)
    private String username;

    // 昵称
    private String name;

    // 状态，0离线 1在线
    private Integer online;

    //  竞猜币（积分）数量
    private Integer score;

    // 微信用户表示
    private String openid;

    // 头像
    private String avatar;
}
