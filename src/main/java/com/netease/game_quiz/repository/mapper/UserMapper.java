package com.netease.game_quiz.repository.mapper;

import com.netease.game_quiz.pojo.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 查询所有用户信息
 * */
@Mapper
public interface UserMapper {

    List<User> getlist();

    @Select("SELECT * FROM user where id = #{id}")
    User getById(Long id);

    @Insert("INSERT INTO user(username, email, birthdate, is_active) VALUES(#{username}, #{email}, #{birthdate}, #{isActive})")
    void addUser(User user);
}
