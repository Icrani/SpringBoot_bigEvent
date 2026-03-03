package com.yys.bigevent.service;

import com.yys.bigevent.pojo.Article;
import com.yys.bigevent.pojo.PageBean;

import java.util.List;

public interface ArticleService {

    PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state);

    void add(Article article);

    Article detail(Integer id);

    void updateArticle(Article article);

    void delete(Integer id);
}
