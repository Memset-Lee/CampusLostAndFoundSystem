package org.example.controller;

import org.example.pojo.Result;
import org.example.pojo.User;
import org.example.service.impl.UserListServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@RestController
public class UserListController {
    @Autowired
    private UserListServiceImpl userListServiceImpl;

    @GetMapping("/api/getUserInfos")
    public Result getUserInfos(@RequestParam("page") Long page,
                               @RequestParam("pageSize") Long pageSize,
                               @RequestParam("searchText") String searchText) {
        return Result.success("success", userListServiceImpl.getUserInfos(page, pageSize, searchText));
    }

    @PostMapping("/api/addUserInfo")
    public Result addUserInfo(@RequestParam("userName") String userName,
                              @RequestParam("password") String password,
                              @RequestParam("gender") String gender,
                              @RequestParam("age") Long age,
                              @RequestParam("studentNumber") String studentNumber,
                              @RequestParam("phoneNumber") String phoneNumber,
                              @RequestParam("avatar") MultipartFile avatar) throws IOException {
        boolean check = userListServiceImpl.addUserInfo(userName, password, gender, age, studentNumber, phoneNumber, avatar);
        if (check) {
            return Result.success("新增用户信息成功！");
        } else {
            return Result.error("用户名已存在！");
        }
    }

    @PostMapping("/api/deleteUserInfo")
    public Result deleteUserInfo(@RequestBody User user) {
        boolean check = userListServiceImpl.deleteUserInfo(user.getUserName());
        if (check) {
            return Result.success("删除用户信息成功！");
        } else {
            return Result.error("用户已有发布或认领记录，无法删除！");
        }
    }
}
