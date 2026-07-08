package org.example.service;

import org.example.pojo.ReleaseApplications;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
public interface ReleaseApplicationService {
    public ReleaseApplications getReleaseApplicationInfos(Long page, Long pageSize, String searchText, String userName);

    public void agreeRelease(Long releaseResultId);

    public void refuseRelease(Long releaseResultId);
}
