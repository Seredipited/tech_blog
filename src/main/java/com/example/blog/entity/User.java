package com.example.blog.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private String avatar;
    private String nickname;
    private String bio;
    private String website;
    private String github;
    private String company;
    private String location;
    private String representativeWorks;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
