package org.example.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.example.pojo.ClaimApplication;
import org.example.pojo.ClaimResult;

import java.util.List;

@Mapper
public interface ClaimResultMapper {
    @Select("select count(*) from claim_result_info where item_id = #{itemId}")
    Long getClaimResultCountByItemId(Long itemId);

    @Select("select count(*) from claim_result_info where claimant = #{claimant}")
    Long getClaimResultCountByClaimant(String claimant);

    @Select("select count(*) from claim_result_info, item_info where claim_result_info.item_id = item_info.item_id and item_info.item_name like '%' + #{searchText} + '%'")
    Long getClaimApplicationCountBySearchText(String searchText);

    @Select("select count(*) from claim_result_info, item_info where claim_result_info.item_id = item_info.item_id and item_info.item_name like '%' + #{searchText} + '%' and claim_result_info.claimant = #{claimant}")
    Long getClaimApplicationCountBySearchTextAndClaimant(String searchText, String claimant);

    @Select("select item_id from claim_result_info where claim_result_id = #{claimResultId}")
    Long getItemIdByClaimResultId(Long claimResultId);

    @Select("select claim_result_info.claim_result_id, item_info.item_name, item_info.item_description, item_info.image_url, item_info.found_location, item_info.claim_location, claim_result_info.claimant, claim_result_info.claim_result from claim_result_info, item_info where claim_result_info.item_id = item_info.item_id and item_info.item_name like '%' + #{searchText} + '%' order by claim_result_info.claim_result_id desc offset (#{page} - 1) * #{pageSize} rows fetch next #{pageSize} rows only")
    List<ClaimApplication> getClaimApplicationsBySearchText(Long page, Long pageSize, String searchText);

    @Select("select claim_result_info.claim_result_id, item_info.item_name, item_info.item_description, item_info.image_url, item_info.found_location, item_info.claim_location, claim_result_info.claimant, claim_result_info.claim_result from claim_result_info, item_info where claim_result_info.item_id = item_info.item_id and item_info.item_name like '%' + #{searchText} + '%' and claim_result_info.claimant = #{claimant} order by claim_result_info.claim_result_id desc offset (#{page} - 1) * #{pageSize} rows fetch next #{pageSize} rows only")
    List<ClaimApplication> getClaimApplicationsBySearchTextAndClaimant(Long page, Long pageSize, String searchText, String claimant);

    @Insert("insert into claim_result_info (item_id, claimant, claim_result) values (#{itemId}, #{claimant}, #{claimResult})")
    void insertClaimResult(ClaimResult claimResult);

    @Update("update claim_result_info set claimant = #{newUserName} where claimant = #{userName}")
    void updateClaimantByUserName(String userName, String newUserName);

    @Update("update claim_result_info set claim_result = #{claimResult} where item_id = #{itemId}")
    void updateClaimResultByItemId(Long itemId, String claimResult);
}
