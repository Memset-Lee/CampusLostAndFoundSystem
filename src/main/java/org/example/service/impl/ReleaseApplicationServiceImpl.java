package org.example.service.impl;

import org.example.mapper.ItemMapper;
import org.example.mapper.ReleaseResultMapper;
import org.example.mapper.UserMapper;
import org.example.pojo.ReleaseApplications;
import org.example.service.ReleaseApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ReleaseApplicationServiceImpl implements ReleaseApplicationService {
    @Autowired
    UserMapper userMapper;

    @Autowired
    ItemMapper itemMapper;

    @Autowired
    ReleaseResultMapper releaseResultMapper;

    @Override
    public ReleaseApplications getReleaseApplicationInfos(Long page, Long pageSize, String searchText, String userName) {
        String identity = userMapper.getIdentityByUserName(userName);
        if (identity.equals("管理员")) {
            return new ReleaseApplications(releaseResultMapper.getReleaseApplicationsBySearchText(page, pageSize, searchText), releaseResultMapper.getReleaseApplicationCountBySearchText(searchText));
        } else {
            return new ReleaseApplications(releaseResultMapper.getReleaseApplicationsBySearchTextAndReleaser(page, pageSize, searchText, userName), releaseResultMapper.getReleaseApplicationCountBySearchTextAndReleaser(searchText, userName));
        }
    }

    @Override
    public void agreeRelease(Long releaseResultId) {
        Long itemId = releaseResultMapper.getItemIdByReleaseResultId(releaseResultId);
        itemMapper.updateReleaseStatusByItemId(itemId, "已发布");
        releaseResultMapper.updateReleaseResultByItemId(itemId, "已同意");
    }

    @Override
    public void refuseRelease(Long releaseResultId) {
        Long itemId = releaseResultMapper.getItemIdByReleaseResultId(releaseResultId);
        itemMapper.updateReleaseStatusByItemId(itemId, "未发布");
        releaseResultMapper.updateReleaseResultByItemId(itemId, "已拒绝");
    }
}
