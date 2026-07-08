package org.example.controller;

import org.example.pojo.Result;
import org.example.pojo.User;
import org.example.service.impl.LoginServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoginController {
    @Autowired
    private LoginServiceImpl loginServiceImpl;

    @PostMapping("/api/login")
    public Result login(@RequestBody User user) {
        boolean check = loginServiceImpl.login(user.getUserName(), user.getPassword());
        if (check) {
            return Result.success("登录成功！", loginServiceImpl.getLoginData(user.getUserName()));
        } else {
            return Result.error("用户名或密码错误！");
        }
    }
}
