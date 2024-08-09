package com.netease.game_quiz.service.admin;

import com.netease.game_quiz.common.exception.BaseException;
import com.netease.game_quiz.common.result.Result;
import com.netease.game_quiz.pojo.entity.Admin;
import com.netease.game_quiz.pojo.entity.User;
import com.netease.game_quiz.repository.mapper.AccountMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.DigestUtils;

@Service
public class AccountService {
    @Autowired
    private AccountMapper accountMapper;

    public Result<Admin> login(String username, String password) {
        // 1. 根据用户名查询数据库中的数据
        Admin admin = accountMapper.getByUsername(username);
        if (admin == null) {
            throw new BaseException("用户不存在");
        }

        // 2. 判断密码是否正确
       password = DigestUtils.md5DigestAsHex(password.getBytes());
       if (!password.equals(admin.getPassword())) {
           return Result.error("密码错误");
       }

       return Result.success(admin);
    }

    public void addAdmin(Admin admin) {
        Admin res = accountMapper.getByUsername(admin.getUsername());
        if (res != null) {
            throw new BaseException("用户名已存在");
        }

        admin.setPassword(DigestUtils.md5DigestAsHex(admin.getPassword().getBytes()));
        accountMapper.insert(admin);
    }
}
