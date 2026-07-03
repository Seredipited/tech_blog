package com.example.blog.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Activity {
    private Long id;
    private String title;
    private String content;
    private String coverImage;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private String location;
    private Integer maxParticipants;
    private Integer currentParticipants;
    private Integer viewCount;
    private Integer likeCount;
    private Integer collectCount;
    private Long organizerId;
    private Integer status;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    // 关联数据
    private User organizer;
    private Boolean isLiked;
    private Boolean isCollected;
    private Boolean isRegistered;
}
