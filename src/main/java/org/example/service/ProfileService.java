package org.example.service;

import org.example.pojo.User;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
public interface ProfileService {
    public User getUserInfo(String userName);

    public boolean saveUserInfo(String userName, String newUserName, String newPassword, String newGender, Long newAge, String newStudentNumber, String newPhoneNumber, MultipartFile newAvatar) throws IOException;
}
