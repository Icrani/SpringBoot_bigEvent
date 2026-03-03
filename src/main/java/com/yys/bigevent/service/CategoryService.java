package com.yys.bigevent.service;

import com.yys.bigevent.pojo.Category;

import java.util.List;

public interface CategoryService {
    void add(Category category);

    List<Category> list();

    Category detail(Integer id);

    void updateCategory(Category category);

    void deleteCategory(Integer id);
}
