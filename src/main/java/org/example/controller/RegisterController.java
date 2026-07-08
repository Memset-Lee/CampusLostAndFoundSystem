package org.example.controller;

import org.example.pojo.Result;
import org.example.pojo.User;
import org.example.service.impl.RegisterServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegisterController {
    @Autowired
    private RegisterServiceImpl registerServiceImpl;

    @PostMapping("/api/register")
    public Result register(@RequestBody User user) {
        boolean check = registerServiceImpl.register(user.getUserName(),user.getPassword());
        if (check) {
            return Result.success("注册成功！");
        } else {
            return Result.error("用户名已存在！");
        }

    }
}
