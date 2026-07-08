package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.pojo.Item;

import java.util.List;

@Mapper
public interface ItemMapper {
    @Select("select count(*) from item_info where release_status = '已发布'")
    Long getReleasedItemCount();

    @Select("select count(*) from item_info where release_status = '已发布' and claim_status = '处理中'")
    Long getProcessingItemCount();

    @Select("select count(*) from item_info where release_status = '已发布' and claim_status = '已认领'")
    Long getRecoveredItemCount();

    @Select("select count(*) from item_info where release_status = '已发布' and claim_status = '未认领'")
    Long getUnrecoveredItemCount();

    @Select("select count(*) from item_info where release_status = '已发布' and claim_status = '未认领' and item_name like '%' + #{searchText} + '%'")
    Long getUnrecoveredItemCountBySearchText(String searchText);

    @Select("select image_url from item_info where item_id = #{itemId}")
    String getImageUrlByItemId(Long itemId);

    @Select("select * from item_info where release_status = '已发布' and claim_status = '未认领' and item_name like '%' + #{searchText} + '%' order by item_id desc offset (#{page} - 1) * #{pageSize} rows fetch next #{pageSize} rows only")
    List<Item> getUnrecoveredItemsBySearchText(Long page, Long pageSize, String searchText);

    @Insert("insert into item_info(item_name, item_description, image_url, found_location, claim_location, releaser, claimant, release_status, claim_status) values (#{itemName}, #{itemDescription}, #{imageUrl}, #{foundLocation}, #{claimLocation}, #{releaser}, #{claimant}, #{releaseStatus}, #{claimStatus})")
    @Options(useGeneratedKeys = true, keyProperty = "itemId", keyColumn = "item_id")
    void insertItem(Item item);

    @Update("update item_info set item_name = #{itemName}, item_description = #{itemDescription}, image_url = #{imageUrl}, found_location = #{foundLocation} where item_id = #{itemId}")
    void updateItem(Long itemId, String itemName, String itemDescription, String imageUrl, String foundLocation);

    @Update("update item_info set releaser = #{newUserName} where releaser = #{userName}")
    void updateReleaserByUserName(String userName, String newUserName);

    @Update("update item_info set claimant = #{newUserName} where claimant = #{userName}")
    void updateClaimantByUserName(String userName, String newUserName);

    @Update("update item_info set release_status = #{releaseStatus} where item_id = #{itemId}")
    void updateReleaseStatusByItemId(Long itemId, String releaseStatus);

    @Update("update item_info set claim_status = #{claimStatus} where item_id = #{itemId}")
    void updateClaimStatusByItemId(Long itemId, String claimStatus);

    @Update("update item_info set claimant = #{claimant} where item_id = #{itemId}")
    void updateClaimantByItemId(Long itemId, String claimant);

}
