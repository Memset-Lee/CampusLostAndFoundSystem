package org.example.service.impl;

import org.example.mapper.UserMapper;
import org.example.pojo.User;
import org.example.service.RegisterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RegisterServiceImpl implements RegisterService {
    @Autowired
    private UserMapper userMapper;

    @Override
    public boolean register(String userName, String password) {
        Long num = userMapper.getUserCountByUserName(userName);
        if (num == 0) {
            User user = new User(userName, password, "保密", null, null, null, "https://campus-lost-and-found-system-bucket.oss-cn-hangzhou.aliyuncs.com/avatar.png", "用户");
            userMapper.insertUser(user);
            return true;
        } else {
            return false;
        }
    }
}
