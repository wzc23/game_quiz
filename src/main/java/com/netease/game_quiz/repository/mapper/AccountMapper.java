package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.Admin;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AccountMapper {

    @Select("SELECT * FROM admin WHERE username = #{username}")
    Admin getByUsername(String username);
}
