package com.netease.game_quiz.pojo.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Team {
    private Integer id;

    private String logoPath;

    private String contactPerson;

    private String telephone;

    private String introduction;

    private String name;
}
