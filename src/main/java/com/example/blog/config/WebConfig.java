package com.example.blog.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * 静态资源配置
 * - /uploads/**   -> 本地文件系统中的上传目录
 * - /images/**    -> 前端构建产物中的默认图片
 * - /assets/**    -> 前端构建产物中的 JS/CSS 资源
 */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 文件上传目录
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + System.getProperty("user.dir") + "/uploads/");

        // Vue SPA 构建产物 (classpath:static/)
        registry.addResourceHandler("/assets/**")
                .addResourceLocations("classpath:/static/assets/");

        registry.addResourceHandler("/images/**")
                .addResourceLocations("classpath:/static/images/");

        registry.addResourceHandler("/*.js", "/*.css", "/*.ico", "/*.svg")
                .addResourceLocations("classpath:/static/");
    }
}