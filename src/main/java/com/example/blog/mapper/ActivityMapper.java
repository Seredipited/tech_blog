package com.example.blog.mapper;

import com.example.blog.entity.Activity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ActivityMapper {
    List<Activity> findActivities(@Param("status") Integer status,
                                  @Param("offset") Integer offset,
                                  @Param("limit") Integer limit);

    Activity findById(@Param("id") Long id);

    int insert(Activity activity);

    int update(Activity activity);

    int incrementViewCount(@Param("id") Long id);

    int incrementParticipantCount(@Param("id") Long id);

    int decrementParticipantCount(@Param("id") Long id);
}