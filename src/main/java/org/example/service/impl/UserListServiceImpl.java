package org.example.service.impl;

import org.example.mapper.ClaimResultMapper;
import org.example.mapper.ReleaseResultMapper;
import org.example.mapper.UserMapper;
import org.example.pojo.User;
import org.example.pojo.Users;
import org.example.service.UserListService;
import org.example.util.AliOSSUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class UserListServiceImpl implements UserListService {
    @Autowired
    private UserMapper userMapper;

    @Autowired
    private ReleaseResultMapper releaseResultMapper;

    @Autowired
    private ClaimResultMapper claimResultMapper;

    @Autowired
    private AliOSSUtil aliOSSUtil;

    @Override
    public Users getUserInfos(Long page, Long pageSize, String searchText) {
        return new Users(userMapper.getUsersBySearchText(page, pageSize, searchText), userMapper.getUserCountBySearchText(searchText));
    }

    @Override
    public boolean addUserInfo(String userName, String password, String gender, Long age, String studentNumber, String phoneNumber, MultipartFile avatar) throws IOException {
        if (userMapper.getUserCountByUserName(userName) == 0) {
            String avatarUrl = null;
            try {
                avatarUrl = aliOSSUtil.upload(avatar);
                User user = new User(userName, password, gender, age, studentNumber, phoneNumber, avatarUrl, "用户");
                userMapper.insertUser(user);
            } catch (IOException e) {
                if (avatarUrl != null) {
                    aliOSSUtil.delete(avatarUrl);
                }
                throw e;
            }
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean deleteUserInfo(String userName) {
        if (releaseResultMapper.getReleaseResultCountByReleaser(userName) == 0 && claimResultMapper.getClaimResultCountByClaimant(userName) == 0) {
            String avatarUrl = userMapper.getAvatarUrlByUserName(userName);
            userMapper.deleteUserByUserName(userName);
            if (!avatarUrl.equals("https://campus-lost-and-found-system-bucket.oss-cn-hangzhou.aliyuncs.com/avatar.png")) {
                aliOSSUtil.delete(avatarUrl);
            }
            return true;
        } else {
            return false;
        }
    }
}
