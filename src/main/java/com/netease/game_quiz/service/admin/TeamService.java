package com.netease.game_quiz.service.admin;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.common.properties.NosProperties;
import com.netease.game_quiz.common.result.PageResult;
import com.netease.game_quiz.common.utils.Nos;
import com.netease.game_quiz.pojo.dto.ContestDTO;
import com.netease.game_quiz.pojo.dto.TeamDTO;
import com.netease.game_quiz.pojo.dto.PageDTO;
import com.netease.game_quiz.pojo.entity.Contest;
import com.netease.game_quiz.pojo.entity.Team;
import com.netease.game_quiz.repository.mapper.TeamMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Service
public class TeamService {

    @Autowired
    private TeamMapper teamMapper;

    @Autowired
    private NosProperties nosProperties;

    public PageResult pageQuery(PageDTO pageDTO) {
        PageHelper.startPage(pageDTO.getPage(), pageDTO.getPageSize());

        Page<Team> page = teamMapper.pageQuery(pageDTO);

        long total = page.getTotal();
        List<Team> records = page.getResult();

        return new PageResult(total, records);
    }

    public Team getById(Integer id) {
        return teamMapper.getById(id);
    }

    public void addTeam(TeamDTO teamDTO) {
        Team team = new Team();

        BeanUtils.copyProperties(teamDTO, team);
        teamMapper.addTeam(team);
    }

    public void deleteTeam(Integer id) {
        teamMapper.deleteTeam(id);
    }
    public void updateTeam(TeamDTO teamDTO) {
        Team team = new Team();

        BeanUtils.copyProperties(teamDTO, team);


        teamMapper.updateTeam(team);
    }


    public String uploadTeamLogo(Integer id, MultipartFile image) {
        int index = image.getOriginalFilename().lastIndexOf(".");
        String extName = image.getOriginalFilename().substring(index);
        if (!extName.equals(".png") && !extName.equals(".jpg") && !extName.equals(".jpeg")) {
            throw new BaseException("图片格式不支持！请上传png、jpg、jpeg格式图片");
        }
        String newFileName = UUID.randomUUID().toString() + extName;

        Nos nos = new Nos(
                nosProperties.getAccessKey(),
                nosProperties.getSecretKey(),
                nosProperties.getBucket(),
                nosProperties.getPrivateBucket()
        );

        try {
            nos.putObjectByStream(newFileName, image.getInputStream());
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        String logoUrl = nos.getFileUrl(newFileName, 3600 * 1000L);
        teamMapper.updateTeamLogo(id, logoUrl);
        return logoUrl;
    }
}
