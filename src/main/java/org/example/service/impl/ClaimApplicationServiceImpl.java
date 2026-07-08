package org.example.service.impl;

import org.example.mapper.ClaimResultMapper;
import org.example.mapper.ItemMapper;
import org.example.mapper.UserMapper;
import org.example.pojo.ClaimApplications;
import org.example.service.ClaimApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ClaimApplicationServiceImpl implements ClaimApplicationService {
    @Autowired
    UserMapper userMapper;

    @Autowired
    ItemMapper itemMapper;

    @Autowired
    ClaimResultMapper claimResultMapper;

    @Override
    public ClaimApplications getClaimApplicationInfos(Long page, Long pageSize, String searchText, String userName) {
        String identity = userMapper.getIdentityByUserName(userName);
        if (identity.equals("管理员")) {
            return new ClaimApplications(claimResultMapper.getClaimApplicationsBySearchText(page, pageSize, searchText), claimResultMapper.getClaimApplicationCountBySearchText(searchText));
        } else {
            return new ClaimApplications(claimResultMapper.getClaimApplicationsBySearchTextAndClaimant(page, pageSize, searchText, userName), claimResultMapper.getClaimApplicationCountBySearchTextAndClaimant(searchText, userName));
        }
    }

    @Override
    public void agreeClaim(Long claimResultId) {
        Long itemId = claimResultMapper.getItemIdByClaimResultId(claimResultId);
        itemMapper.updateClaimStatusByItemId(itemId, "已认领");
        claimResultMapper.updateClaimResultByItemId(itemId, "已同意");
    }

    @Override
    public void refuseClaim(Long claimResultId) {
        Long itemId = claimResultMapper.getItemIdByClaimResultId(claimResultId);
        itemMapper.updateClaimantByItemId(itemId, null);
        itemMapper.updateClaimStatusByItemId(itemId, "未认领");
        claimResultMapper.updateClaimResultByItemId(itemId, "已拒绝");
    }
}
