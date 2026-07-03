package com.example.blog.service.impl;

import cn.hutool.crypto.digest.BCrypt;
import com.example.blog.entity.User;
import com.example.blog.mapper.UserMapper;
import com.example.blog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    @Transactional
    public User register(String username, String password, String email, String nickname) {
        if (userMapper.findByUsername(username) != null) {
            throw new RuntimeException("用户名已存在");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(BCrypt.hashpw(password));
        user.setEmail(email);
        user.setNickname(nickname != null ? nickname : username);
        user.setBio("");
        user.setAvatar("/images/default-avatar.png");

        userMapper.insert(user);
        user.setPassword(null);
        return user;
    }

    @Override
    public User login(String username, String password) {
        User user = userMapper.findByUsername(username);
        if (user == null || !BCrypt.checkpw(password, user.getPassword())) {
            throw new RuntimeException("用户名或密码错误");
        }
        user.setPassword(null);
        return user;
    }

    @Override
    public User findById(Long id) {
        User user = userMapper.findById(id);
        if (user != null) {
            user.setPassword(null);
        }
        return user;
    }

    @Override
    public User findByUsername(String username) {
        User user = userMapper.findByUsername(username);
        if (user != null) {
            user.setPassword(null);
        }
        return user;
    }

    @Override
    @Transactional
    public boolean updateProfile(Long id, String email, String nickname, String bio, String avatar) {
        return updateProfile(id, email, nickname, bio, avatar, null, null, null, null, null);
    }

    @Override
    @Transactional
    public boolean updateProfile(Long id, String email, String nickname, String bio, String avatar, String website, String github, String company, String location, String representativeWorks) {
        User user = new User();
        user.setId(id);
        user.setEmail(email);
        user.setNickname(nickname);
        user.setBio(bio);
        user.setAvatar(avatar);
        user.setWebsite(website);
        user.setGithub(github);
        user.setCompany(company);
        user.setLocation(location);
        user.setRepresentativeWorks(representativeWorks);
        return userMapper.update(user) > 0;
    }
}