package com.netease.game_quiz.pojo.dto;

import lombok.Data;

@Data
public class PageDTO {
    //页码
    private int page;

    //每页显示记录数
    private int pageSize;
}
