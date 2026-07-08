package org.example.service.impl;

import org.example.mapper.ClaimResultMapper;
import org.example.mapper.ItemMapper;
import org.example.mapper.ReleaseResultMapper;
import org.example.mapper.UserMapper;
import org.example.pojo.User;
import org.example.service.ProfileService;
import org.example.util.AliOSSUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class ProfileServiceImpl implements ProfileService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private ReleaseResultMapper releaseResultMapper;

    @Autowired
    private ClaimResultMapper claimResultMapper;

    @Autowired
    private AliOSSUtil aliOSSUtil;

    @Override
    public User getUserInfo(String userName) {
        return userMapper.getUserByUserName(userName);
    }

    @Override
    public boolean saveUserInfo(String userName, String newUserName, String newPassword, String newGender, Long newAge, String newStudentNumber, String newPhoneNumber, MultipartFile newAvatar) throws IOException {
        if (newUserName.equals(userName) || userMapper.getUserCountByUserName(newUserName) == 0) {
            String newAvatarUrl = null;
            String avatarUrl = userMapper.getAvatarUrlByUserName(userName);
            if (newAvatar != null) {
                try {
                    newAvatarUrl = aliOSSUtil.upload(newAvatar);
                    userMapper.updateUser(userName, newUserName, newPassword, newGender, newAge, newStudentNumber, newPhoneNumber, newAvatarUrl);
                    itemMapper.updateReleaserByUserName(userName, newUserName);
                    itemMapper.updateClaimantByUserName(userName, newUserName);
                    releaseResultMapper.updateReleaserByUserName(userName, newUserName);
                    claimResultMapper.updateClaimantByUserName(userName, newUserName);
                    if (!avatarUrl.equals("https://campus-lost-and-found-system-bucket.oss-cn-hangzhou.aliyuncs.com/avatar.png")) {
                        aliOSSUtil.delete(avatarUrl);
                    }
                } catch (IOException e) {
                    if (newAvatarUrl != null) {
                        aliOSSUtil.delete(newAvatarUrl);
                    }
                    throw e;
                }
            } else {
                userMapper.updateUser(userName, newUserName, newPassword, newGender, newAge, newStudentNumber, newPhoneNumber, avatarUrl);
                itemMapper.updateReleaserByUserName(userName, newUserName);
                itemMapper.updateClaimantByUserName(userName, newUserName);
                releaseResultMapper.updateReleaserByUserName(userName, newUserName);
                claimResultMapper.updateClaimantByUserName(userName, newUserName);
            }
            return true;
        } else {
            return false;
        }
    }
}
