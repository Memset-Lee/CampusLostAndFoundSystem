package org.example.service.impl;

import org.example.mapper.ItemMapper;
import org.example.mapper.UserMapper;
import org.example.pojo.Statistic;
import org.example.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HomeServiceImpl implements HomeService {
    @Autowired
    private ItemMapper itemMapper;

    @Autowired
    private UserMapper userMapper;

    @Override
    public String getAvatar(String userName) {
        return userMapper.getAvatarUrlByUserName(userName);
    }

    @Override
    public Statistic getStatistic() {
        return new Statistic(itemMapper.getReleasedItemCount(), itemMapper.getProcessingItemCount(), itemMapper.getRecoveredItemCount(), itemMapper.getUnrecoveredItemCount());
    }
}
