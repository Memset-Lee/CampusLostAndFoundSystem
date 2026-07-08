package org.example.mapper;

import org.apache.ibatis.annotations.*;
import org.example.pojo.User;

import java.util.List;

@Mapper
public interface UserMapper {
    @Select("select count(*) from user_info where user_name = #{userName}")
    Long getUserCountByUserName(String userName);

    @Select("select count(*) from user_info where user_name = #{userName} and password = #{password}")
    Long getUserCountByUserNameAndPassword(String userName, String password);

    @Select("select count(*) from user_info where user_name like '%' + #{searchText} + '%'")
    Long getUserCountBySearchText(String searchText);

    @Select("select [identity] from user_info where user_name = #{userName}")
    String getIdentityByUserName(String userName);

    @Select("select avatar_url from user_info where user_name = #{userName}")
    String getAvatarUrlByUserName(String userName);

    @Select("select * from user_info where user_name = #{userName}")
    User getUserByUserName(String userName);

    @Select("select * from user_info where user_name like '%' + #{searchText} + '%' order by user_name asc offset (#{page} - 1) * #{pageSize} rows fetch next #{pageSize} rows only")
    List<User> getUsersBySearchText(Long page, Long pageSize, String searchText);

    @Insert("insert into user_info values (#{userName}, #{password}, #{gender}, #{age}, #{studentNumber}, #{phoneNumber}, #{avatarUrl}, #{identity})")
    void insertUser(User user);

    @Update("update user_info set user_name = #{newUserName}, password = #{newPassword}, gender = #{newGender}, age = #{newAge}, student_number = #{newStudentNumber}, phone_number = #{newPhoneNumber}, avatar_url = #{newAvatarUrl} where user_name = #{userName}")
    void updateUser(String userName, String newUserName, String newPassword, String newGender, Long newAge, String newStudentNumber, String newPhoneNumber, String newAvatarUrl);

    @Delete("delete from user_info where user_name = #{userName}")
    void deleteUserByUserName(String userName);
}
