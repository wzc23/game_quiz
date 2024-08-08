package com.netease.game_quiz.controller.admin;
import com.netease.game_quiz.common.properties.JwtProperties;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.common.utils.JwtUtil;
import com.netease.game_quiz.pojo.dto.AdminLoginDTO;
import com.netease.game_quiz.pojo.entity.Admin;
import com.netease.game_quiz.pojo.vo.AdminVO;
import com.netease.game_quiz.service.admin.AccountService;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/api/quiz/admin/account")
@Api(tags = "管理员登录退出")
public class AccountController {
    @Autowired
    private AccountService accountService;

    @Autowired
    private JwtProperties jwtProperties;

    @PostMapping ("/login")
    @ApiOperation("管理员登录")
    public Result<AdminVO> login(@RequestBody AdminLoginDTO adminLoginDTO) {
        log.info("admin login username:{}, password:{}", adminLoginDTO.getUsername(), adminLoginDTO.getPassword());

        Result<Admin> result = accountService.login(adminLoginDTO.getUsername(), adminLoginDTO.getPassword());
        if (result.getCode() == 0) {
            return Result.error(result.getMsg());
        }

        // 获取jwt令牌
        Admin admin = result.getData();
        Map<String, Object> claims = new HashMap<>();
        claims.put("adminId", admin.getId());
        String token = JwtUtil.createJWT(
                jwtProperties.getAdminSecretKey(),
                jwtProperties.getAdminTtl(),
                claims);

        AdminVO adminVO = AdminVO.builder()
                .id(admin.getId())
                .username(admin.getUsername())
                .name(admin.getName())
                .token(token)
                .build();
        return Result.success(adminVO);
    }

    @PostMapping ("/register")
    @ApiOperation("管理员注册")
    public Result login(@RequestBody Admin admin) {
        log.info("admin register username:{}, password:{}", admin.getUsername(), admin.getPassword());
        accountService.addAdmin(admin);
        return Result.success();

    }

}
