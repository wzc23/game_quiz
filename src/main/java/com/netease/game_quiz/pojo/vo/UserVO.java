package com.netease.game_quiz.pojo.vo;

import io.swagger.annotations.ApiModel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@ApiModel("用户VO")
public class UserVO {
    Integer id;

    String name;

    Integer online;

    Integer score;

    String avatar;

    String token;
}
