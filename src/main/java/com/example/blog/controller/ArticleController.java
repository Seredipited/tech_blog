package com.example.blog.controller;

import com.example.blog.common.Result;
import com.example.blog.entity.Article;
import com.example.blog.service.ArticleService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@Controller
@RequestMapping("/api/article")
public class ArticleController {

    @Autowired
    private ArticleService articleService;

    @GetMapping("/list")
    @ResponseBody
    public Result<Map<String, Object>> getArticles(@RequestParam(required = false) Integer categoryId,
                                                    @RequestParam(required = false) String keyword,
                                                    @RequestParam(defaultValue = "1") Integer page,
                                                    @RequestParam(defaultValue = "10") Integer pageSize) {
        Map<String, Object> data = articleService.getArticles(categoryId, keyword, page, pageSize);
        return Result.success(data);
    }

    @GetMapping("/hot")
    @ResponseBody
    public Result<?> getHotArticles(@RequestParam(defaultValue = "5") Integer limit) {
        return Result.success(articleService.getHotArticles(limit));
    }

    @GetMapping("/{id}")
    @ResponseBody
    public Result<Article> getArticleById(@PathVariable Long id) {
        Article article = articleService.getArticleById(id);
        if (article != null) {
            return Result.success(article);
        }
        return Result.error("文章不存在");
    }

    @PostMapping("/create")
    @ResponseBody
    public Result<Long> createArticle(@RequestBody Article article, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        article.setAuthorId(userId);
        
        if (article.getStatus() == null) {
            article.setStatus(1);
        }
        
        Long articleId = articleService.createArticle(article);
        return Result.success(articleId);
    }

    @PutMapping("/update")
    @ResponseBody
    public Result<Void> updateArticle(@RequestBody Article article, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        Article existingArticle = articleService.getArticleById(article.getId());
        
        if (existingArticle == null) {
            return Result.error("文章不存在");
        }
        
        if (!existingArticle.getAuthorId().equals(userId)) {
            return Result.error(403, "无权修改此文章");
        }

        boolean success = articleService.updateArticle(article);
        return success ? Result.success() : Result.error("更新失败");
    }

    @DeleteMapping("/{id}")
    @ResponseBody
    public Result<Void> deleteArticle(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        Article article = articleService.getArticleById(id);
        
        if (article == null) {
            return Result.error("文章不存在");
        }
        
        if (!article.getAuthorId().equals(userId)) {
            return Result.error(403, "无权删除此文章");
        }

        boolean success = articleService.deleteArticle(id);
        return success ? Result.success() : Result.error("删除失败");
    }

    @PostMapping("/{id}/like")
    @ResponseBody
    public Result<Void> likeArticle(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = articleService.likeArticle(userId, id);
        return success ? Result.success() : Result.error("已点赞");
    }

    @DeleteMapping("/{id}/like")
    @ResponseBody
    public Result<Void> unlikeArticle(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = articleService.unlikeArticle(userId, id);
        return success ? Result.success() : Result.error("未点赞");
    }

    @PostMapping("/{id}/collect")
    @ResponseBody
    public Result<Void> collectArticle(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = articleService.collectArticle(userId, id);
        return success ? Result.success() : Result.error("已收藏");
    }

    @DeleteMapping("/{id}/collect")
    @ResponseBody
    public Result<Void> uncollectArticle(@PathVariable Long id, HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        boolean success = articleService.uncollectArticle(userId, id);
        return success ? Result.success() : Result.error("未收藏");
    }

    @GetMapping("/collected")
    @ResponseBody
    public Result<List<Article>> getCollectedArticles(HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        List<Article> articles = articleService.getCollectedArticles(userId);
        return Result.success(articles);
    }

    @GetMapping("/liked")
    @ResponseBody
    public Result<List<Article>> getLikedArticles(HttpSession session) {
        Object currentUser = session.getAttribute("currentUser");
        if (currentUser == null) {
            return Result.error(401, "请先登录");
        }

        Long userId = ((com.example.blog.entity.User) currentUser).getId();
        List<Article> articles = articleService.getLikedArticles(userId);
        return Result.success(articles);
    }
}