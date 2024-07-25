package com.netease.game_quiz.repository.mapper;

import com.github.pagehelper.Page;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.pojo.entity.Team;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface TeamMapper {
    Page<Team> pageQuery(PageDTO pageDTO);

    @Select("SELECT * FROM team WHERE id = #{id}")
    Team getById(Integer id);

    @Insert("INSERT INTO team(id, logo_path, contact_person, telephone, introduction, name)" +
            " VALUES(#{id}, #{logoPath}, #{contactPerson}, #{telephone}, #{introduction}, #{name})")
    void addTeam(Team team);

    @Delete("DELETE FROM team WHERE id = #{id}")
    void deleteTeam(Integer id);

    @Update("UPDATE team " +
            "SET id = #{id}, logo_path = #{logoPath}, contact_person = #{contactPerson}, telephone = #{telephone}, introduction = #{introduction},name = #{name} WHERE id = #{id}")
    void updateTeam(Team team);

    @Update("UPDATE team SET logo_path = #{logoUrl} WHERE id = #{id}")
    void updateTeamLogo(@Param("id")Integer id, @Param("logoUrl") String logoUrl);
/*
    List<Team> getlist();

    @Select("SELECT * FROM user where id = #{id}")
    Team getById(Long id);

    @Insert("INSERT INTO user(id, logopath, contactPerson, telephone, introduction, name) VALUES(#{id}, #{logopath}, #{contactPerson}, #{introduction}, #{name})")
    void addTeam(Team team);
    */

}
