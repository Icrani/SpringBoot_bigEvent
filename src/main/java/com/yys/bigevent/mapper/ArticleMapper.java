package com.yys.bigevent.mapper;

import com.yys.bigevent.pojo.Article;
import com.yys.bigevent.pojo.PageBean;
import org.apache.ibatis.annotations.*;

import java.util.List;


@Mapper
public interface ArticleMapper {


    //添加文章
    @Insert("insert into article(title,content,category_id,state,create_time,update_time,create_user,cover_img) " +
            "values(#{title},#{content},#{categoryId},#{state},now(),now(),#{createUser},#{coverImg})")
    void add(Article article);



    List<Article> list(Integer userId, Integer categoryId, String state);



    @Select("select * from article where id=#{id}")
    Article detail(Integer id);


    @Update("update article set title=#{title},content=#{content},category_id=#{categoryId},state=#{state},update_time=now(),cover_img=#{coverImg} where id=#{id}")
    void updateArticle(Article article);

    @Delete("delete from article where id=#{id}")
    void delete(Integer id);
}
