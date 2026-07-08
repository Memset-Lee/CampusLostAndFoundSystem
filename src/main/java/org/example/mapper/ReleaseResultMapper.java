package org.example.mapper;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;
import org.example.pojo.ReleaseApplication;
import org.example.pojo.ReleaseResult;

import java.util.List;

@Mapper
public interface ReleaseResultMapper {
    @Select("select count(*) from release_result_info where releaser = #{releaser}")
    Long getReleaseResultCountByReleaser(String releaser);

    @Select("select count(*) from release_result_info, item_info where release_result_info.item_id = item_info.item_id and item_info.item_name like '%' + #{searchText} + '%'")
    Long getReleaseApplicationCountBySearchText(String searchText);

    @Select("select count(*) from release_result_info, item_info where release_result_info.item_id = item_info.item_id and item_info.item_name like '%' + #{searchText} + '%' and release_result_info.releaser = #{releaser}")
    Long getReleaseApplicationCountBySearchTextAndReleaser(String searchText, String releaser);

    @Select("select item_id from release_result_info where release_result_id = #{releaseResultId}")
    Long getItemIdByReleaseResultId(Long releaseResultId);

    @Select("select release_result_info.release_result_id, item_info.item_name, item_info.item_description, item_info.image_url, item_info.found_location, item_info.claim_location, release_result_info.releaser, release_result_info.release_result from release_result_info, item_info where release_result_info.item_id = item_info.item_id and item_info.item_name like '%' + #{searchText} + '%' order by release_result_info.release_result_id desc offset (#{page} - 1) * #{pageSize} rows fetch next #{pageSize} rows only")
    List<ReleaseApplication> getReleaseApplicationsBySearchText(Long page, Long pageSize, String searchText);

    @Select("select release_result_info.release_result_id, item_info.item_name, item_info.item_description, item_info.image_url, item_info.found_location, item_info.claim_location, release_result_info.releaser, release_result_info.release_result from release_result_info, item_info where release_result_info.item_id = item_info.item_id and item_info.item_name like '%' + #{searchText} + '%' and release_result_info.releaser = #{releaser} order by release_result_info.release_result_id desc offset (#{page} - 1) * #{pageSize} rows fetch next #{pageSize} rows only")
    List<ReleaseApplication> getReleaseApplicationsBySearchTextAndReleaser(Long page, Long pageSize, String searchText, String releaser);

    @Insert("insert into release_result_info(item_id, releaser, release_result) values(#{itemId}, #{releaser}, #{releaseResult})")
    void insertReleaseResult(ReleaseResult releaseResult);

    @Update("update release_result_info set releaser = #{newUserName} where releaser = #{userName}")
    void updateReleaserByUserName(String userName, String newUserName);

    @Update("update release_result_info set release_result = #{releaseResult} where item_id = #{itemId}")
    void updateReleaseResultByItemId(Long itemId, String releaseResult);
}
