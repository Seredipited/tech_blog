package com.example.blog.controller;

import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * SPA 前端路由 -- 所有非 /api/** 的请求转发到 index.html，
 * 由 Vue Router 接管前端路由。
 */
@Controller
public class PageController implements ErrorController {

    /**
     * 匹配所有非 API 路径，转发到 Vue SPA 入口。
     * 注意: /api/** 请求由对应的 @RestController 处理，不会被此映射捕获。
     */
    @RequestMapping(value = {
            "/",
            "/login",
            "/register",
            "/article/**",
            "/activity/**",
            "/profile",
            "/write",
            "/search"
    })
    public String forwardToIndex() {
        return "forward:/index.html";
    }
}