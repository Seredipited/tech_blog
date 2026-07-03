package com.example.blog.mapper;

import com.example.blog.entity.Article;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import java.util.List;

@Mapper
public interface ArticleMapper {
    List<Article> findArticles(@Param("categoryId") Integer categoryId,
                               @Param("keyword") String keyword,
                               @Param("offset") Integer offset,
                               @Param("limit") Integer limit);

    Article findById(@Param("id") Long id);

    int insert(Article article);

    int update(Article article);

    int delete(@Param("id") Long id);

    int incrementViewCount(@Param("id") Long id);

    int incrementLikeCount(@Param("id") Long id);

    int decrementLikeCount(@Param("id") Long id);

    int incrementCollectCount(@Param("id") Long id);

    int decrementCollectCount(@Param("id") Long id);

    int incrementCommentCount(@Param("id") Long id);

    int decrementCommentCount(@Param("id") Long id);

    List<Article> findHotArticles(@Param("limit") Integer limit);

    List<Article> findHotArticlesWithSort(@Param("limit") Integer limit, @Param("sortBy") String sortBy);

    int countArticles(@Param("categoryId") Integer categoryId, @Param("keyword") String keyword);
}