package org.example.service;

import org.example.pojo.Items;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Transactional(rollbackFor = Exception.class, propagation = Propagation.REQUIRED)
public interface LostAndFoundService {
    public Items getItemInfos(Long page, Long pageSize, String searchText);

    public void claimItem(Long itemId, String userName);

    public void addItemInfo(String userName, String itemName, String itemDescription, String foundLocation, MultipartFile image) throws IOException;

    public void saveItemInfo (Long itemId, String itemName, String itemDescription, String foundLocation, MultipartFile image) throws IOException;

    public boolean deleteItemInfo(Long itemId);
}
