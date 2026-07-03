package com.example.blog.controller;

import com.example.blog.common.FileUploadUtil;
import com.example.blog.common.Result;
import com.example.blog.entity.User;
import com.example.blog.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    @ResponseBody
    public Result<User> register(@RequestParam String username,
                                  @RequestParam String password,
                                  @RequestParam(required = false) String email,
                                  @RequestParam(required = false) String nickname) {
        try {
            User user = userService.register(username, password, email, nickname);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping("/login")
    @ResponseBody
    public Result<User> login(@RequestParam String username,
                               @RequestParam String password,
                               HttpSession session) {
        try {
            User user = userService.login(username, password);
            session.setAttribute("currentUser", user);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @GetMapping("/logout")
    @ResponseBody
    public Result<Void> logout(HttpSession session) {
        session.removeAttribute("currentUser");
        return Result.success();
    }

    @GetMapping("/current")
    @ResponseBody
    public Result<User> getCurrentUser(HttpSession session) {
        User user = (User) session.getAttribute("currentUser");
        if (user != null) {
            return Result.success(user);
        }
        return Result.error(401, "未登录");
    }

    @GetMapping("/{id}")
    @ResponseBody
    public Result<User> getUserById(@PathVariable Long id) {
        User user = userService.findById(id);
        if (user != null) {
            return Result.success(user);
        }
        return Result.error("用户不存在");
    }

    @PutMapping("/profile")
    @ResponseBody
    public Result<Void> updateProfile(@RequestParam(required = false) String email,
                                       @RequestParam(required = false) String nickname,
                                       @RequestParam(required = false) String bio,
                                       @RequestParam(required = false) String avatar,
                                       @RequestParam(required = false) String website,
                                       @RequestParam(required = false) String github,
                                       @RequestParam(required = false) String company,
                                       @RequestParam(required = false) String location,
                                       @RequestParam(required = false) String representativeWorks,
                                       HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        boolean success = userService.updateProfile(currentUser.getId(), email, nickname, bio, avatar, website, github, company, location, representativeWorks);
        if (success) {
            currentUser = userService.findById(currentUser.getId());
            session.setAttribute("currentUser", currentUser);
            return Result.success();
        }
        return Result.error("更新失败");
    }

    @PostMapping("/upload-avatar")
    @ResponseBody
    public Result<String> uploadAvatar(@RequestParam("avatar") MultipartFile file,
                                        HttpSession session) {
        User currentUser = (User) session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        try {
            String avatarUrl = FileUploadUtil.uploadAvatar(file);
            
            boolean success = userService.updateProfile(currentUser.getId(), null, null, null, avatarUrl, null, null, null, null, null);
            if (success) {
                currentUser = userService.findById(currentUser.getId());
                session.setAttribute("currentUser", currentUser);
                return Result.success(avatarUrl);
            }
            return Result.error("更新头像失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}