package com.example.blog.service.impl;

import com.example.blog.entity.Activity;
import com.example.blog.mapper.*;
import com.example.blog.service.ActivityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ActivityServiceImpl implements ActivityService {

    @Autowired
    private ActivityMapper activityMapper;

    @Autowired
    private ActivityRegistrationMapper registrationMapper;

    @Autowired
    private LikeRecordMapper likeRecordMapper;

    @Autowired
    private CollectRecordMapper collectRecordMapper;

    @Override
    public Map<String, Object> getActivities(Integer status, Integer page, Integer pageSize) {
        if (page == null || page < 1) page = 1;
        if (pageSize == null || pageSize < 1) pageSize = 10;

        int offset = (page - 1) * pageSize;
        List<Activity> activities = activityMapper.findActivities(status, offset, pageSize);
        int total = activities.size();

        Map<String, Object> result = new HashMap<>();
        result.put("list", activities);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);

        return result;
    }

    @Override
    public Activity getActivityById(Long id) {
        activityMapper.incrementViewCount(id);
        return activityMapper.findById(id);
    }

    @Override
    @Transactional
    public boolean registerActivity(Long userId, Long activityId) {
        if (registrationMapper.exists(userId, activityId)) {
            return false;
        }
        registrationMapper.insert(userId, activityId);
        activityMapper.incrementParticipantCount(activityId);
        return true;
    }

    @Override
    @Transactional
    public boolean cancelRegistration(Long userId, Long activityId) {
        if (!registrationMapper.exists(userId, activityId)) {
            return false;
        }
        registrationMapper.delete(userId, activityId);
        activityMapper.decrementParticipantCount(activityId);
        return true;
    }

    @Override
    @Transactional
    public boolean likeActivity(Long userId, Long activityId) {
        if (likeRecordMapper.exists(userId, null, activityId, null)) {
            return false;
        }
        likeRecordMapper.insert(userId, null, activityId, null);
        return true;
    }

    @Override
    @Transactional
    public boolean unlikeActivity(Long userId, Long activityId) {
        if (!likeRecordMapper.exists(userId, null, activityId, null)) {
            return false;
        }
        likeRecordMapper.delete(userId, null, activityId, null);
        return true;
    }

    @Override
    @Transactional
    public boolean collectActivity(Long userId, Long activityId) {
        if (collectRecordMapper.exists(userId, null, activityId)) {
            return false;
        }
        collectRecordMapper.insert(userId, null, activityId);
        return true;
    }

    @Override
    @Transactional
    public boolean uncollectActivity(Long userId, Long activityId) {
        if (!collectRecordMapper.exists(userId, null, activityId)) {
            return false;
        }
        collectRecordMapper.delete(userId, null, activityId);
        return true;
    }
}