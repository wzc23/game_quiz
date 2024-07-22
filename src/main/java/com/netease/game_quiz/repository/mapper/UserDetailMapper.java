package com.netease.game_quiz.repository.mapper;

import com.github.pagehelper.Page;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.User;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserDetailMapper {
    @Select("SELECT * FROM user")
    Page<User> pageQuery(PageDTO pageDTO);

    @Delete("DELETE FROM user WHERE id = #{id}")
    void deleteUser(Integer id);
}
