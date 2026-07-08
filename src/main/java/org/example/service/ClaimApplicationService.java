package org.example.service;

import org.example.pojo.ClaimApplications;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
public interface ClaimApplicationService {
    public ClaimApplications getClaimApplicationInfos(Long page, Long pageSize, String searchText, String userName);

    public void agreeClaim(Long claimResultId);

    public void refuseClaim(Long claimResultId);
}
