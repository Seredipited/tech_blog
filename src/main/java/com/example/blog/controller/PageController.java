package com.example.blog.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class PageController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @GetMapping("/article/{id}")
    public String articleDetail() {
        return "article-detail";
    }

    @GetMapping("/activity/{id}")
    public String activityDetail() {
        return "activity-detail";
    }

    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }

    @GetMapping("/write")
    public String write() {
        return "write-article";
    }

    @GetMapping("/search")
    public String search() {
        return "search";
    }
}