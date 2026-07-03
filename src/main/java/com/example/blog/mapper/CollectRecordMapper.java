package com.example.blog.mapper;

import com.example.blog.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface CollectRecordMapper {
    int insert(@Param("userId") Long userId,
               @Param("articleId") Long articleId,
               @Param("activityId") Long activityId);

    int delete(@Param("userId") Long userId,
               @Param("articleId") Long articleId,
               @Param("activityId") Long activityId);

    boolean exists(@Param("userId") Long userId,
                   @Param("articleId") Long articleId,
                   @Param("activityId") Long activityId);

    List<Article> findCollectedArticles(@Param("userId") Long userId);
}