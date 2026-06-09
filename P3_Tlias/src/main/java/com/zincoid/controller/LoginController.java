package com.zincoid.controller;

import com.zincoid.pojo.Emp;
import com.zincoid.pojo.LoginInfo;
import com.zincoid.pojo.Result;
import com.zincoid.service.EmpService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RequestMapping("/login")
@RestController
public class LoginController
{
    @Autowired
    private EmpService empService;

    /**
     * 登录
     */
    @PostMapping
    public Result login(@RequestBody Emp emp) {
        log.info("[LoginController] 登录 - {}", emp);
        LoginInfo info = empService.login(emp);
        if (info == null)
            return Result.error("用户名或密码错误");
        return Result.success(info);
    }
}
