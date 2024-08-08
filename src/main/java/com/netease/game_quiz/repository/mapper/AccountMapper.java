package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.Admin;
import com.netease.game_quiz.pojo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface AccountMapper {

    @Select("SELECT * FROM admin WHERE username = #{username}")
    Admin getByUsername(String username);

    @Insert("INSERT INTO admin(id, name, username, password) VALUES(#{id}, #{name}, #{username}, #{password})")
    void insert(Admin admin);
}
