package com.example.blog.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Comment {
    private Long id;
    private String content;
    private Long userId;
    private Long articleId;
    private Long activityId;
    private Long parentId;
    private Long replyToUserId;
    private Integer likeCount;
    private LocalDateTime createTime;

    // 关联数据
    private User user;
    private User replyToUser;
    private Boolean isLiked;
}
