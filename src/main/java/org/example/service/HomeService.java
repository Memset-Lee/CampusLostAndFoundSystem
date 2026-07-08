package org.example.service;

import org.example.pojo.Statistic;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
public interface HomeService {
    public String getAvatar(String userName);

    public Statistic getStatistic();
}
