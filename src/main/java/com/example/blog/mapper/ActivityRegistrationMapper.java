package com.example.blog.mapper;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

@Mapper
public interface ActivityRegistrationMapper {
    int insert(@Param("userId") Long userId, @Param("activityId") Long activityId);

    int delete(@Param("userId") Long userId, @Param("activityId") Long activityId);

    boolean exists(@Param("userId") Long userId, @Param("activityId") Long activityId);

    int countByActivityId(@Param("activityId") Long activityId);
}