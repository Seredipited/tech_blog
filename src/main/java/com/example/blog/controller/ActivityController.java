package com.example.blog.controller;

import com.example.blog.common.Result;
import com.example.blog.entity.Activity;
import com.example.blog.service.ActivityService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Controller
@RequestMapping("/api/activity")
public class ActivityController {

    @Autowired
    private ActivityService activityService;

    @GetMapping("/list")
    @ResponseBody
    public Result<Map<String, Object>> getActivities(@RequestParam(required = false) Integer status,
                                                      @RequestParam(defaultValue = "1") Integer page,
                                                      @RequestParam(defaultValue = "10") Integer pageSize) {
        Map<String, Object> data = activityService.getActivities(status, page, pageSize);
        return Result.success(data);
    }

    @GetMapping("/{id}")
    @ResponseBody
    public Result<Activity> getActivityById(@PathVariable Long id) {
        Activity activity = activityService.getActivityById(id);
        if (activity != null) {
            return Result.success(activity);
        }
        return Result.error("活动不存在");
    }

    @PostMapping("/{id}/register")
    @ResponseBody
    public Result<Void> registerActivity(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = activityService.registerActivity(userId, id);
        return success ? Result.success() : Result.error("已报名");
    }

    @DeleteMapping("/{id}/register")
    @ResponseBody
    public Result<Void> cancelRegistration(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = activityService.cancelRegistration(userId, id);
        return success ? Result.success() : Result.error("未报名");
    }

    @PostMapping("/{id}/like")
    @ResponseBody
    public Result<Void> likeActivity(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = activityService.likeActivity(userId, id);
        return success ? Result.success() : Result.error("已点赞");
    }

    @DeleteMapping("/{id}/like")
    @ResponseBody
    public Result<Void> unlikeActivity(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = activityService.unlikeActivity(userId, id);
        return success ? Result.success() : Result.error("未点赞");
    }

    @PostMapping("/{id}/collect")
    @ResponseBody
    public Result<Void> collectActivity(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = activityService.collectActivity(userId, id);
        return success ? Result.success() : Result.error("已收藏");
    }

    @DeleteMapping("/{id}/collect")
    @ResponseBody
    public Result<Void> uncollectActivity(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = activityService.uncollectActivity(userId, id);
        return success ? Result.success() : Result.error("未收藏");
    }
}