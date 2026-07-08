package org.example.service.impl;

import org.example.mapper.UserMapper;
import org.example.pojo.LoginResponse;
import org.example.service.LoginService;
import org.example.util.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean login(String userName, String password) {
        Long num = userMapper.getUserCountByUserNameAndPassword(userName, password);
        return num != 0;
    }

    @Override
    public LoginResponse getLoginData(String userName) {
        Map<String, Object> map = new HashMap<>();
        map.put("userName", userName);
        String identity = userMapper.getIdentityByUserName(userName);
        return new LoginResponse(JwtUtil.generateJwt(map), identity);
    }
}
