package com.example.blog.controller;

import com.example.blog.common.Result;
import com.example.blog.entity.Comment;
import com.example.blog.service.CommentService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@Controller
@RequestMapping("/api/comment")
public class CommentController {

    @Autowired
    private CommentService commentService;

    @GetMapping("/article/{articleId}")
    @ResponseBody
    public Result<List<Comment>> getArticleComments(@PathVariable Long articleId) {
        return Result.success(commentService.getCommentsByArticleId(articleId));
    }

    @GetMapping("/activity/{activityId}")
    @ResponseBody
    public Result<List<Comment>> getActivityComments(@PathVariable Long activityId) {
        return Result.success(commentService.getCommentsByActivityId(activityId));
    }

    @PostMapping("/create")
    @ResponseBody
    public Result<Comment> createComment(@RequestBody Comment comment, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        comment.setUserId(userId);

        Comment created = commentService.createComment(comment);
        return Result.success(created);
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public Result<Void> deleteComment(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        boolean success = commentService.deleteComment(id);
        return success ? Result.success() : Result.error("删除失败");
    }

    @PostMapping("/{id}/like")
    @ResponseBody
    public Result<Void> likeComment(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = commentService.likeComment(userId, id);
        return success ? Result.success() : Result.error("已点赞");
    }

    @DeleteMapping("/{id}/like")
    @ResponseBody
    public Result<Void> unlikeComment(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = commentService.unlikeComment(userId, id);
        return success ? Result.success() : Result.error("未点赞");
    }
}