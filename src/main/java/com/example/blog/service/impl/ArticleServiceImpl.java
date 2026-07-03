package com.example.blog.service.impl;

import com.example.blog.entity.Article;
import com.example.blog.mapper.*;
import com.example.blog.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private LikeRecordMapper likeRecordMapper;

    @Autowired
    private CollectRecordMapper collectRecordMapper;

    @Override
    public Map<String, Object> getArticles(Integer categoryId, String keyword, Integer page, Integer pageSize) {
        if (page == null || page < 1) page = 1;
        if (pageSize == null || pageSize < 1) pageSize = 10;

        int offset = (page - 1) * pageSize;
        List<Article> articles = articleMapper.findArticles(categoryId, keyword, offset, pageSize);
        int total = articleMapper.countArticles(categoryId, keyword);

        Map<String, Object> result = new HashMap<>();
        result.put("list", articles);
        result.put("total", total);
        result.put("page", page);
        result.put("pageSize", pageSize);
        result.put("totalPages", (total + pageSize - 1) / pageSize);

        return result;
    }

    @Override
    public Article getArticleById(Long id) {
        articleMapper.incrementViewCount(id);
        return articleMapper.findById(id);
    }

    @Override
    public List<Article> getHotArticles(Integer limit) {
        if (limit == null || limit < 1) limit = 5;
        return articleMapper.findHotArticles(limit);
    }

    @Override
    public List<Article> getHotArticles(Integer limit, String sortBy) {
        if (limit == null || limit < 1) limit = 5;
        return articleMapper.findHotArticlesWithSort(limit, sortBy);
    }

    @Override
    @Transactional
    public Long createArticle(Article article) {
        articleMapper.insert(article);
        return article.getId();
    }

    @Override
    @Transactional
    public boolean updateArticle(Article article) {
        return articleMapper.update(article) > 0;
    }

    @Override
    @Transactional
    public boolean deleteArticle(Long id) {
        return articleMapper.delete(id) > 0;
    }

    @Override
    @Transactional
    public boolean likeArticle(Long userId, Long articleId) {
        if (likeRecordMapper.exists(userId, articleId, null, null)) {
            return false;
        }
        likeRecordMapper.insert(userId, articleId, null, null);
        articleMapper.incrementLikeCount(articleId);
        return true;
    }

    @Override
    @Transactional
    public boolean unlikeArticle(Long userId, Long articleId) {
        if (!likeRecordMapper.exists(userId, articleId, null, null)) {
            return false;
        }
        likeRecordMapper.delete(userId, articleId, null, null);
        articleMapper.decrementLikeCount(articleId);
        return true;
    }

    @Override
    @Transactional
    public boolean collectArticle(Long userId, Long articleId) {
        if (collectRecordMapper.exists(userId, articleId, null)) {
            return false;
        }
        collectRecordMapper.insert(userId, articleId, null);
        articleMapper.incrementCollectCount(articleId);
        return true;
    }

    @Override
    @Transactional
    public boolean uncollectArticle(Long userId, Long articleId) {
        if (!collectRecordMapper.exists(userId, articleId, null)) {
            return false;
        }
        collectRecordMapper.delete(userId, articleId, null);
        articleMapper.decrementCollectCount(articleId);
        return true;
    }

    @Override
    public List<Article> getCollectedArticles(Long userId) {
        return collectRecordMapper.findCollectedArticles(userId);
    }

    @Override
    public List<Article> getLikedArticles(Long userId) {
        return likeRecordMapper.findLikedArticles(userId);
    }
}