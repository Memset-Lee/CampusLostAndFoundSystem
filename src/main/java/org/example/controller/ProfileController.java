package org.example.controller;

import io.jsonwebtoken.Claims;
import org.example.pojo.Result;
import org.example.service.impl.ProfileServiceImpl;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
public class ProfileController {
    @Autowired
    private ProfileServiceImpl profileServiceImpl;

    @GetMapping("/api/getUserInfo")
    public Result getUserInfo(@RequestHeader String token) {
        Claims claims = JwtUtil.parseJwt(token);
        String userName = claims.get("userName").toString();
        return Result.success("success", profileServiceImpl.getUserInfo(userName));
    }

    @PostMapping("/api/saveUserInfo")
    public Result saveUserInfo(@RequestParam("oldUserName") String userName,
                               @RequestParam("userName") String newUserName,
                               @RequestParam("password") String newPassword,
                               @RequestParam("gender") String newGender,
                               @RequestParam("age") Long newAge,
                               @RequestParam("studentNumber") String newStudentNumber,
                               @RequestParam("phoneNumber") String newPhoneNumber,
                               @RequestParam(value = "avatar", required = false) MultipartFile newAvatar) throws IOException {
        boolean check = profileServiceImpl.saveUserInfo(userName, newUserName, newPassword, newGender, newAge, newStudentNumber, newPhoneNumber, newAvatar);
        if (check) {
            Map<String, Object> map = new HashMap<>();
            map.put("userName", newUserName);
            return Result.success("编辑用户信息成功！", JwtUtil.generateJwt(map));
        } else {
            return Result.error("用户名已存在！");
        }
    }
}
