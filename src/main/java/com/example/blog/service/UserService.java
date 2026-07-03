package com.example.blog.service;

import com.example.blog.entity.User;

public interface UserService {
    User register(String username, String password, String email, String nickname);
    User login(String username, String password);
    User findById(Long id);
    User findByUsername(String username);
    boolean updateProfile(Long id, String email, String nickname, String bio, String avatar);
    boolean updateProfile(Long id, String email, String nickname, String bio, String avatar, String website, String github, String company, String location, String representativeWorks);
}