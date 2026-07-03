package com.example.blog.service;

import com.example.blog.entity.Activity;
import java.util.List;
import java.util.Map;

public interface ActivityService {
    Map<String, Object> getActivities(Integer status, Integer page, Integer pageSize);
    Activity getActivityById(Long id);
    boolean registerActivity(Long userId, Long activityId);
    boolean cancelRegistration(Long userId, Long activityId);
    boolean likeActivity(Long userId, Long activityId);
    boolean unlikeActivity(Long userId, Long activityId);
    boolean collectActivity(Long userId, Long activityId);
    boolean uncollectActivity(Long userId, Long activityId);
}