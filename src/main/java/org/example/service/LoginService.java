package org.example.service;

import org.example.pojo.LoginResponse;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
public interface LoginService {
    public boolean login(String userName, String password);

    public LoginResponse getLoginData(String userName);
}
