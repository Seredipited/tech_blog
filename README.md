<p align="center">
  <a href="https://spring.io/projects/spring-boot" target="_blank">
    <img src="https://img.shields.io/badge/Spring%20Boot-3.5.13-brightgreen?logo=springboot" alt="Spring Boot">
  </a>
  <a href="https://www.oracle.com/java/technologies/downloads/#java21" target="_blank">
    <img src="https://img.shields.io/badge/Java-21-orange?logo=openjdk" alt="Java">
  </a>
  <a href="https://mybatis.org/" target="_blank">
    <img src="https://img.shields.io/badge/MyBatis-3.0.3-blue?logo=mybatis" alt="MyBatis">
  </a>
  <a href="https://www.thymeleaf.org/" target="_blank">
    <img src="https://img.shields.io/badge/Thymeleaf-3.x-005F0F?logo=thymeleaf" alt="Thymeleaf">
  </a>
  <a href="https://v2.vuejs.org/" target="_blank">
    <img src="https://img.shields.io/badge/Vue-2.x-4FC08D?logo=vuedotjs" alt="Vue">
  </a>
  <a href="https://element.eleme.cn/" target="_blank">
    <img src="https://img.shields.io/badge/Element%20UI-2.x-409EFF?logo=element" alt="Element UI">
  </a>
  <a href="https://www.mysql.com/" target="_blank">
    <img src="https://img.shields.io/badge/MySQL-8.0-4479A1?logo=mysql" alt="MySQL">
  </a>
  <a href="./LICENSE">
    <img src="https://img.shields.io/badge/License-MIT-yellow.svg" alt="License">
  </a>
</p>

<h1 align="center">TechBlog 技术博客</h1>

<p align="center">
  基于 Spring Boot 3 + MyBatis + Thymeleaf + Vue 2 的全栈技术博客社区，模拟 CSDN 核心功能，集成用户系统、文章发布、活动管理、评论互动、点赞收藏、全站搜索等完整特性。
</p>

<p align="center">
  <a href="#-功能特性">功能特性</a> •
  <a href="#-技术栈">技术栈</a> •
  <a href="#-快速开始">快速开始</a> •
  <a href="#-项目结构">项目结构</a> •
  <a href="#-接口文档">接口文档</a> •
  <a href="#-数据库设计">数据库设计</a> •
  <a href="#-项目截图">项目截图</a>
</p>

---

## ✨ 功能特性

### 👤 用户系统
- **注册 / 登录** — Session 会话认证 + BCrypt 密码加密，保障账户安全
- **个人中心** — 支持编辑昵称、头像、个人简介、社交链接（GitHub、个人网站等）
- **代表作品** — 展示个人代表性项目或作品

### 📝 文章管理
- **发布与编辑** — 支持 Markdown 编辑器，所见即所得
- **分类浏览** — 按技术分类筛选文章，快速定位感兴趣的内容
- **全文搜索** — 关键词搜索文章标题与摘要，精准匹配
- **热门排行** — 综合权重算法排序（阅读量 × 0.3 + 点赞 × 0.5 + 收藏 × 0.2）
- **阅读量统计** — 每次阅读自动计入浏览量
- **封面图片** — 支持上传文章封面图

### 💬 互动功能
- **点赞** — 文章、活动、评论均可点赞
- **收藏** — 文章、活动一键收藏，个人中心随时查看
- **评论** — 文章评论区 & 活动评论区独立管理，支持回复互动

### 🎉 活动系统
- **活动发布** — 创建线下/线上技术活动
- **在线报名** — 用户一键报名 / 取消报名
- **名额限制** — 设定最大参与人数，名额满后自动截止

### 📸 图片上传
- 文章封面 & 用户头像上传
- 支持 JPG / PNG / GIF / WebP 格式，最大 10MB

---

## 🛠 技术栈

### 后端

| 技术 | 版本 | 用途 |
|------|------|------|
| **Spring Boot** | 3.5.13 | 核心框架，提供自动配置与依赖管理 |
| **MyBatis** | 3.0.3 | ORM 持久层框架，SQL 灵活可控 |
| **MySQL** | 8.0+ | 关系型数据库 |
| **Druid** | 1.2.20 | 阿里巴巴数据库连接池，监控与优化 |
| **Thymeleaf** | 3.x | 服务端模板引擎，渲染 HTML 页面 |
| **Hutool** | 5.8.25 | Java 工具类库（BCrypt 加密等） |
| **Lombok** | - | 简化 Java Bean 代码 |

### 前端

| 技术 | 版本 | 用途 |
|------|------|------|
| **Vue.js** | 2.x | 渐进式前端框架，数据驱动视图 |
| **Element UI** | 2.x | 饿了么桌面端组件库，统一 UI 风格 |
| **Axios** | - | HTTP 客户端，请求后端 API |
| **Markdown** | - | 文章编辑器 |

### 架构特点
- **前后端分离**设计 — HTML 通过 Ajax 调用 RESTful API
- **Session 认证** — 服务端会话管理，简单可靠
- **RESTful API** — 统一 JSON 响应格式（`Result` 封装）

---

## 🚀 快速开始

### 环境要求

| 工具 | 版本要求 |
|------|----------|
| JDK | 21+ |
| Maven | 3.6+ |
| MySQL | 8.0+ |
| IDE | IntelliJ IDEA（推荐） |

### 1. 克隆项目

```bash
git clone https://github.com/Seredipited/tech-blog.git
cd tech-blog
```

### 2. 创建数据库

在 MySQL 中执行 `sql/init.sql` 脚本：

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS tech_blog DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE tech_blog;

-- 建表语句见 sql/init.sql
```

或者直接导入：

```bash
mysql -u root -p < sql/init.sql
```

### 3. 修改配置文件

编辑 `src/main/resources/application.yml`，修改数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/tech_blog?useUnicode=true&characterEncoding=utf-8&serverTimezone=Asia/Shanghai
    username: root
    password: 你的数据库密码
```

### 4. 启动项目

```bash
# 使用 Maven 打包并运行
mvn clean package -DskipTests
java -jar target/tech_blog-0.0.1-SNAPSHOT.jar

# 或直接使用 Maven 插件启动
mvn spring-boot:run
```

启动成功后访问：**http://localhost:8080**

### 5. 体验

- 首页：`http://localhost:8080/`
- 注册：`http://localhost:8080/register`
- 登录：`http://localhost:8080/login`
- 写文章：`http://localhost:8080/write`
- 个人中心：`http://localhost:8080/profile`

---

## 📂 项目结构

```
tech_blog
├── sql/
│   └── init.sql                        # 数据库初始化脚本
├── src/main/java/com/example/blog/
│   ├── TechBlogApplication.java        # 启动入口
│   ├── common/
│   │   ├── FileUploadUtil.java         # 文件上传工具
│   │   └── Result.java                 # 统一响应结果封装
│   ├── config/
│   │   ├── MybatisConfig.java          # MyBatis 配置
│   │   └── WebConfig.java              # 静态资源映射
│   ├── controller/
│   │   ├── ArticleController.java      # 文章 API
│   │   ├── ActivityController.java     # 活动 API
│   │   ├── UserController.java         # 用户 API
│   │   ├── CommentController.java      # 评论 API
│   │   ├── CategoryController.java     # 分类 API
│   │   ├── UploadController.java       # 上传 API
│   │   └── PageController.java         # 页面路由
│   ├── entity/                         # 实体类
│   │   ├── User.java
│   │   ├── Article.java
│   │   ├── Activity.java
│   │   ├── Comment.java
│   │   └── Category.java
│   ├── mapper/                         # MyBatis Mapper 接口
│   │   ├── UserMapper.java
│   │   ├── ArticleMapper.java
│   │   ├── ActivityMapper.java
│   │   ├── CommentMapper.java
│   │   ├── CategoryMapper.java
│   │   ├── LikeRecordMapper.java
│   │   ├── CollectRecordMapper.java
│   │   └── ActivityRegistrationMapper.java
│   ├── service/                        # 业务层
│   │   └── impl/
│   │       ├── UserServiceImpl.java
│   │       ├── ArticleServiceImpl.java
│   │       ├── ActivityServiceImpl.java
│   │       ├── CommentServiceImpl.java
│   │       └── CategoryServiceImpl.java
├── src/main/resources/
│   ├── application.yml                 # 主配置文件
│   ├── mapper/                         # MyBatis XML 映射
│   │   ├── UserMapper.xml
│   │   ├── ArticleMapper.xml
│   │   ├── ActivityMapper.xml
│   │   ├── CommentMapper.xml
│   │   ├── CategoryMapper.xml
│   │   ├── LikeRecordMapper.xml
│   │   ├── CollectRecordMapper.xml
│   │   └── ActivityRegistrationMapper.xml
│   └── templates/                      # Thymeleaf 页面模板
│       ├── index.html                  # 首页
│       ├── login.html                  # 登录页
│       ├── register.html               # 注册页
│       ├── article-detail.html         # 文章详情
│       ├── activity-detail.html        # 活动详情
│       ├── write-article.html          # 写文章
│       ├── profile.html                # 个人中心
│       ├── search.html                 # 搜索页
│       └── fragments/
│           └── header.html             # 公共头部导航
└── pom.xml
```

---

## 📡 接口文档

### 用户模块

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | `/api/user/register` | 用户注册 |
| POST | `/api/user/login` | 用户登录 |
| GET | `/api/user/logout` | 退出登录 |
| GET | `/api/user/current` | 获取当前登录用户 |
| GET | `/api/user/{id}` | 获取用户信息 |
| PUT | `/api/user/profile` | 更新个人资料 |
| POST | `/api/user/upload-avatar` | 上传头像 |

### 文章模块

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/article/list` | 文章列表（分页、分类、搜索） |
| GET | `/api/article/hot` | 热门文章 |
| GET | `/api/article/{id}` | 文章详情 |
| POST | `/api/article/create` | 发布文章 |
| PUT | `/api/article/update` | 编辑文章 |
| DELETE | `/api/article/{id}` | 删除文章 |
| POST | `/api/article/{id}/like` | 点赞文章 |
| DELETE | `/api/article/{id}/like` | 取消点赞 |
| POST | `/api/article/{id}/collect` | 收藏文章 |
| DELETE | `/api/article/{id}/collect` | 取消收藏 |
| GET | `/api/article/collected` | 已收藏文章 |
| GET | `/api/article/liked` | 已点赞文章 |

### 活动模块

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/activity/list` | 活动列表 |
| GET | `/api/activity/{id}` | 活动详情 |
| POST | `/api/activity/{id}/register` | 报名活动 |
| DELETE | `/api/activity/{id}/register` | 取消报名 |
| POST | `/api/activity/{id}/like` | 点赞活动 |
| POST | `/api/activity/{id}/collect` | 收藏活动 |

### 评论模块

| 方法 | 路径 | 说明 |
|------|------|------|
| GET | `/api/comment/article/{articleId}` | 文章评论列表 |
| GET | `/api/comment/activity/{activityId}` | 活动评论列表 |
| POST | `/api/comment/create` | 发表评论 |
| DELETE | `/api/comment/{id}` | 删除评论 |
| POST | `/api/comment/{id}/like` | 点赞评论 |

### 统一响应格式

```json
{
  "code": 200,
  "message": "success",
  "data": { }
}
```

---

## 🗄 数据库设计

| 表名 | 说明 |
|------|------|
| `user` | 用户表 — 用户信息、社交链接、代表作品 |
| `article` | 文章表 — 标题、内容、封面、阅读量、点赞/收藏数 |
| `category` | 分类表 — 文章分类 |
| `activity` | 活动表 — 活动信息、起止时间、地点、人数限制 |
| `comment` | 评论表 — 文章/活动评论，支持回复 |
| `like_record` | 点赞记录表 — 用户对文章/活动/评论的点赞 |
| `collect_record` | 收藏记录表 — 用户对文章/活动的收藏 |
| `activity_registration` | 活动报名表 — 用户活动报名记录 |

**ER 关系**：

```
user ──1:N── article          (一个用户发布多篇文章)
user ──1:N── activity         (一个用户组织多个活动)
user ──1:N── comment          (一个用户发表多条评论)
category ──1:N── article      (一个分类下有多篇文章)
user ──M:N── article          (点赞/收藏关系，通过记录表)
user ──M:N── activity         (报名/点赞/收藏关系，通过记录表)
```

---

## 📸 项目截图

<!-- TODO: 添加项目运行截图 -->

> 功能完善中，截图后续补充...

---

## 📋 TODO

- [ ] 管理员后台系统
- [ ] RBAC 权限管理
- [ ] 文章标签系统
- [ ] 消息通知
- [ ] 全站 RSS 订阅
- [ ] 集成 Elasticsearch 搜索引擎
- [ ] Docker 容器化部署
- [ ] 单元测试覆盖

---

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

1. Fork 本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 提交 Pull Request

---

## 📄 License

本项目基于 MIT 协议开源，详见 [LICENSE](./LICENSE) 文件。

---

<p align="center">
  Made with ❤️ by <a href="https://github.com/Seredipited">Seredipited</a>
</p>
