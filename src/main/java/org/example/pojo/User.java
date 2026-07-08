package org.example.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    private String userName;
    private String password;
    private String gender;
    private Long age;
    private String studentNumber;
    private String phoneNumber;
    private String avatarUrl;
    private String identity;
}
