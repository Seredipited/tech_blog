package com.example.blog.service;

import com.example.blog.entity.Article;

import java.util.List;
import java.util.Map;

public interface ArticleService {
    Map<String, Object> getArticles(Integer categoryId, String keyword, Integer page, Integer pageSize);

    Article getArticleById(Long id);

    List<Article> getHotArticles(Integer limit);

    List<Article> getHotArticles(Integer limit, String sortBy);

    Long createArticle(Article article);

    boolean updateArticle(Article article);

    boolean deleteArticle(Long id);

    boolean likeArticle(Long userId, Long articleId);

    boolean unlikeArticle(Long userId, Long articleId);

    boolean collectArticle(Long userId, Long articleId);

    boolean uncollectArticle(Long userId, Long articleId);

    List<Article> getCollectedArticles(Long userId);

    List<Article> getLikedArticles(Long userId);
}