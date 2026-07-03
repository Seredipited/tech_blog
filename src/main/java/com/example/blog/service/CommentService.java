package com.example.blog.service;

import com.example.blog.entity.Comment;
import java.util.List;

public interface CommentService {
    List<Comment> getCommentsByArticleId(Long articleId);
    List<Comment> getCommentsByActivityId(Long activityId);
    Comment createComment(Comment comment);
    boolean deleteComment(Long id);
    boolean likeComment(Long userId, Long commentId);
    boolean unlikeComment(Long userId, Long commentId);
}