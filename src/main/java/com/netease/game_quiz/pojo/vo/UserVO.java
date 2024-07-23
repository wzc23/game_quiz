package com.netease.game_quiz.pojo.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户返回结果类")
public class UserVO {
    Integer id;

    @ApiModelProperty("昵称")
    String name;

    @ApiModelProperty("是否在线 0-离线 1-在线")
    Integer online;

    @ApiModelProperty("积分")
    Integer score;

    @ApiModelProperty("头像")
    String avatar;

    @ApiModelProperty("jwt令牌")
    String token;
}
