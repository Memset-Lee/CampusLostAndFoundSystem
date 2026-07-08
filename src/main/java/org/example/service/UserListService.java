package org.example.service;

import org.example.pojo.Users;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
public interface UserListService {
    public Users getUserInfos(Long page, Long pageSize, String searchText);

    public boolean addUserInfo(String userName, String password, String gender, Long age, String studentNumber, String phoneNumber, MultipartFile avatar) throws IOException;

    public boolean deleteUserInfo(String userName);
}
