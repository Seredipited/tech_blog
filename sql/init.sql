-- ============================================
-- TechBlog 数据库初始化脚本
-- ============================================

CREATE DATABASE IF NOT EXISTS tech_blog
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE tech_blog;

-- ----------------------------
-- 1. 用户表
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`
(
    `id`                   BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username`             VARCHAR(50)  NOT NULL COMMENT '用户名',
    `password`             VARCHAR(255) NOT NULL COMMENT '密码（BCrypt 加密）',
    `email`                VARCHAR(100) DEFAULT NULL COMMENT '邮箱',
    `avatar`               VARCHAR(500) DEFAULT NULL COMMENT '头像URL',
    `nickname`             VARCHAR(50)  DEFAULT NULL COMMENT '昵称',
    `bio`                  VARCHAR(500) DEFAULT NULL COMMENT '个人简介',
    `website`              VARCHAR(255) DEFAULT NULL COMMENT '个人网站',
    `github`               VARCHAR(255) DEFAULT NULL COMMENT 'GitHub 主页',
    `company`              VARCHAR(100) DEFAULT NULL COMMENT '公司',
    `location`             VARCHAR(100) DEFAULT NULL COMMENT '所在地',
    `representative_works` VARCHAR(500) DEFAULT NULL COMMENT '代表作品',
    `create_time`          DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`          DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `uk_username` (`username`) USING BTREE,
    UNIQUE KEY `uk_email` (`email`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT ='用户表';

-- ----------------------------
-- 2. 分类表
-- ----------------------------
DROP TABLE IF EXISTS `category`;
CREATE TABLE `category`
(
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '分类ID',
    `name`        VARCHAR(50)  NOT NULL COMMENT '分类名称',
    `description` VARCHAR(255) DEFAULT NULL COMMENT '分类描述',
    `create_time` DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `uk_name` (`name`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT ='分类表';

-- ----------------------------
-- 3. 文章表
-- ----------------------------
DROP TABLE IF EXISTS `article`;
CREATE TABLE `article`
(
    `id`              BIGINT       NOT NULL AUTO_INCREMENT COMMENT '文章ID',
    `title`           VARCHAR(200) NOT NULL COMMENT '文章标题',
    `summary`         VARCHAR(500) DEFAULT NULL COMMENT '文章摘要',
    `content`         LONGTEXT COMMENT '文章内容（Markdown）',
    `cover_image`     VARCHAR(500) DEFAULT NULL COMMENT '封面图片URL',
    `author_id`       BIGINT       NOT NULL COMMENT '作者ID',
    `category_id`     BIGINT       DEFAULT NULL COMMENT '分类ID',
    `view_count`      INT          DEFAULT 0 COMMENT '阅读量',
    `like_count`      INT          DEFAULT 0 COMMENT '点赞数',
    `collect_count`   INT          DEFAULT 0 COMMENT '收藏数',
    `comment_count`   INT          DEFAULT 0 COMMENT '评论数',
    `status`          TINYINT      DEFAULT 1 COMMENT '状态：1-已发布 0-草稿',
    `create_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`     DATETIME     DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_author_id` (`author_id`) USING BTREE,
    KEY `idx_category_id` (`category_id`) USING BTREE,
    KEY `idx_create_time` (`create_time`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT ='文章表';

-- ----------------------------
-- 4. 活动表
-- ----------------------------
DROP TABLE IF EXISTS `activity`;
CREATE TABLE `activity`
(
    `id`                   BIGINT        NOT NULL AUTO_INCREMENT COMMENT '活动ID',
    `title`                VARCHAR(200)  NOT NULL COMMENT '活动标题',
    `content`              TEXT COMMENT '活动详情',
    `cover_image`          VARCHAR(500)  DEFAULT NULL COMMENT '封面图片URL',
    `start_time`           DATETIME      NOT NULL COMMENT '开始时间',
    `end_time`             DATETIME      NOT NULL COMMENT '结束时间',
    `location`             VARCHAR(255)  DEFAULT NULL COMMENT '活动地点',
    `max_participants`     INT           DEFAULT 0 COMMENT '最大参与人数（0表示不限）',
    `current_participants` INT           DEFAULT 0 COMMENT '当前报名人数',
    `view_count`           INT           DEFAULT 0 COMMENT '浏览量',
    `like_count`           INT           DEFAULT 0 COMMENT '点赞数',
    `collect_count`        INT           DEFAULT 0 COMMENT '收藏数',
    `organizer_id`         BIGINT        NOT NULL COMMENT '组织者ID',
    `status`               TINYINT       DEFAULT 1 COMMENT '状态：1-进行中 0-已结束',
    `create_time`          DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`          DATETIME      DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_organizer_id` (`organizer_id`) USING BTREE,
    KEY `idx_start_time` (`start_time`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT ='活动表';

-- ----------------------------
-- 5. 评论表
-- ----------------------------
DROP TABLE IF EXISTS `comment`;
CREATE TABLE `comment`
(
    `id`             BIGINT   NOT NULL AUTO_INCREMENT COMMENT '评论ID',
    `content`        TEXT     NOT NULL COMMENT '评论内容',
    `user_id`        BIGINT   NOT NULL COMMENT '评论者ID',
    `article_id`     BIGINT   DEFAULT NULL COMMENT '文章ID（文章评论）',
    `activity_id`    BIGINT   DEFAULT NULL COMMENT '活动ID（活动评论）',
    `parent_id`      BIGINT   DEFAULT NULL COMMENT '父评论ID（回复时使用）',
    `reply_to_user_id` BIGINT DEFAULT NULL COMMENT '被回复用户ID',
    `like_count`     INT      DEFAULT 0 COMMENT '点赞数',
    `create_time`    DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    KEY `idx_article_id` (`article_id`) USING BTREE,
    KEY `idx_activity_id` (`activity_id`) USING BTREE,
    KEY `idx_user_id` (`user_id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT ='评论表';

-- ----------------------------
-- 6. 点赞记录表
-- ----------------------------
DROP TABLE IF EXISTS `like_record`;
CREATE TABLE `like_record`
(
    `id`          BIGINT   NOT NULL AUTO_INCREMENT COMMENT '记录ID',
    `user_id`     BIGINT   NOT NULL COMMENT '用户ID',
    `article_id`  BIGINT   DEFAULT NULL COMMENT '文章ID',
    `activity_id` BIGINT   DEFAULT NULL COMMENT '活动ID',
    `comment_id`  BIGINT   DEFAULT NULL COMMENT '评论ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `uk_user_article` (`user_id`, `article_id`) USING BTREE,
    UNIQUE KEY `uk_user_activity` (`user_id`, `activity_id`) USING BTREE,
    UNIQUE KEY `uk_user_comment` (`user_id`, `comment_id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT ='点赞记录表';

-- ----------------------------
-- 7. 收藏记录表
-- ----------------------------
DROP TABLE IF EXISTS `collect_record`;
CREATE TABLE `collect_record`
(
    `id`          BIGINT   NOT NULL AUTO_INCREMENT COMMENT '记录ID',
    `user_id`     BIGINT   NOT NULL COMMENT '用户ID',
    `article_id`  BIGINT   DEFAULT NULL COMMENT '文章ID',
    `activity_id` BIGINT   DEFAULT NULL COMMENT '活动ID',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `uk_user_article` (`user_id`, `article_id`) USING BTREE,
    UNIQUE KEY `uk_user_activity` (`user_id`, `activity_id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT ='收藏记录表';

-- ----------------------------
-- 8. 活动报名表
-- ----------------------------
DROP TABLE IF EXISTS `activity_registration`;
CREATE TABLE `activity_registration`
(
    `id`          BIGINT   NOT NULL AUTO_INCREMENT COMMENT '记录ID',
    `user_id`     BIGINT   NOT NULL COMMENT '用户ID',
    `activity_id` BIGINT   NOT NULL COMMENT '活动ID',
    `status`      TINYINT  DEFAULT 1 COMMENT '状态：1-已报名 0-已取消',
    `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`) USING BTREE,
    UNIQUE KEY `uk_user_activity` (`user_id`, `activity_id`) USING BTREE
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_unicode_ci COMMENT ='活动报名表';

-- ----------------------------
-- 初始数据：分类
-- ----------------------------
INSERT INTO `category` (`name`, `description`) VALUES
    ('Java', 'Java 技术相关文章'),
    ('Python', 'Python 技术相关文章'),
    ('前端', '前端开发技术相关文章'),
    ('数据库', '数据库技术相关文章'),
    ('人工智能', 'AI / 机器学习相关文章'),
    ('云计算', '云计算与 DevOps 相关文章'),
    ('架构设计', '系统架构与设计模式相关文章'),
    ('其他', '其他技术话题');
