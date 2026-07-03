package com.example.blog.mapper;

import com.example.blog.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface LikeRecordMapper {
    int insert(@Param("userId") Long userId,
               @Param("articleId") Long articleId,
               @Param("activityId") Long activityId,
               @Param("commentId") Long commentId);

    int delete(@Param("userId") Long userId,
               @Param("articleId") Long articleId,
               @Param("activityId") Long activityId,
               @Param("commentId") Long commentId);

    boolean exists(@Param("userId") Long userId,
                   @Param("articleId") Long articleId,
                   @Param("activityId") Long activityId,
                   @Param("commentId") Long commentId);

    List<Article> findLikedArticles(@Param("userId") Long userId);
}