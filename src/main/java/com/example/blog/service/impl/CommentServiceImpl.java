package com.example.blog.service.impl;

import com.example.blog.entity.Comment;
import com.example.blog.mapper.*;
import com.example.blog.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentMapper commentMapper;

    @Autowired
    private ArticleMapper articleMapper;

    @Autowired
    private ActivityMapper activityMapper;

    @Autowired
    private LikeRecordMapper likeRecordMapper;

    @Override
    public List<Comment> getCommentsByArticleId(Long articleId) {
        return commentMapper.findByArticleId(articleId);
    }

    @Override
    public List<Comment> getCommentsByActivityId(Long activityId) {
        return commentMapper.findByActivityId(activityId);
    }

    @Override
    @Transactional
    public Comment createComment(Comment comment) {
        commentMapper.insert(comment);

        if (comment.getArticleId() != null) {
            articleMapper.incrementCommentCount(comment.getArticleId());
        }

        return commentMapper.findById(comment.getId());
    }

    @Override
    @Transactional
    public boolean deleteComment(Long id) {
        Comment comment = commentMapper.findById(id);
        if (comment == null) {
            return false;
        }

        commentMapper.delete(id);

        if (comment.getArticleId() != null) {
            articleMapper.decrementCommentCount(comment.getArticleId());
        }

        return true;
    }

    @Override
    @Transactional
    public boolean likeComment(Long userId, Long commentId) {
        if (likeRecordMapper.exists(userId, null, null, commentId)) {
            return false;
        }
        likeRecordMapper.insert(userId, null, null, commentId);
        commentMapper.incrementLikeCount(commentId);
        return true;
    }

    @Override
    @Transactional
    public boolean unlikeComment(Long userId, Long commentId) {
        if (!likeRecordMapper.exists(userId, null, null, commentId)) {
            return false;
        }
        likeRecordMapper.delete(userId, null, null, commentId);
        commentMapper.decrementLikeCount(commentId);
        return true;
    }
}