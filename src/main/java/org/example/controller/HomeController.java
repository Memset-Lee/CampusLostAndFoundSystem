package org.example.controller;

import io.jsonwebtoken.Claims;
import org.example.pojo.Result;
import org.example.service.impl.HomeServiceImpl;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @Autowired
    private HomeServiceImpl homeServiceImpl;

    @GetMapping("/api/getAvatar")
    public Result getAvatar(@RequestHeader String token) {
        Claims claims = JwtUtil.parseJwt(token);
        String userName = claims.get("userName").toString();
        return Result.success("success", homeServiceImpl.getAvatar(userName));
    }

    @GetMapping("/api/getStatistic")
    public Result getStatistic() {
        return Result.success("success", homeServiceImpl.getStatistic());
    }
}
