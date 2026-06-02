package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.Category;

import java.util.List;

public interface CategoryService extends IService<Category> {
    List<Category> getCategoryList(Long userId, Integer type);
    void addCategory(Long userId, Category category);
    void deleteCategory(Long userId, Long categoryId);
}