package com.yys.bigevent.service.impl;

import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.yys.bigevent.mapper.ArticleMapper;
import com.yys.bigevent.pojo.Article;
import com.yys.bigevent.pojo.PageBean;
import com.yys.bigevent.service.ArticleService;
import com.yys.bigevent.utils.ThreadLocalUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ArticleServiceImpl implements ArticleService {

    @Autowired
    private ArticleMapper articleMapper;


    @Override
    public PageBean<Article> list(Integer pageNum, Integer pageSize, Integer categoryId, String state) {

        //创建PageBean对象
        PageBean<Article> pb = new PageBean<>();

        //开启分页查询
        PageHelper.startPage(pageNum, pageSize);

        Map<String,Object> map = ThreadLocalUtil.get();
        Integer UserId = (Integer) map.get("id");

        List<Article> articles = articleMapper.list(UserId, categoryId, state);

        Page<Article> p = (Page<Article>) articles;

        pb.setTotal(p.getTotal());
        pb.setItems(p.getResult());
        return pb;



    }

    @Override
    public void add(Article article) {
        Map<String,Object> map = ThreadLocalUtil.get();
        Integer UserId = (Integer) map.get("id");
        article.setCreateUser(UserId);

        articleMapper.add(article);


    }

    @Override
    public Article detail(Integer id) {

        return articleMapper.detail(id);

    }

    @Override
    public void updateArticle(Article article) {

        articleMapper.updateArticle(article);

    }

    @Override
    public void delete(Integer id) {
        articleMapper.delete(id);
    }
}
