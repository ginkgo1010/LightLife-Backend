package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.Category;
import com.lightlife.mapper.CategoryMapper;
import com.lightlife.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl extends ServiceImpl<CategoryMapper, Category> implements CategoryService {

    @Override
    public List<Category> getCategoryList(Long userId, Integer type) {
        LambdaQueryWrapper<Category> wrapper = new LambdaQueryWrapper<>();
        wrapper.and(w -> w.isNull(Category::getUserId).or().eq(Category::getUserId, userId));
        if (type != null) {
            wrapper.eq(Category::getType, type);
        }
        wrapper.orderByAsc(Category::getId);
        return this.list(wrapper);
    }

    @Override
    public void addCategory(Long userId, Category category) {
        category.setUserId(userId);
        this.save(category);
    }

    @Override
    public void deleteCategory(Long userId, Long categoryId) {
        Category category = this.getById(categoryId);
        if (category == null || category.getUserId() == null || !category.getUserId().equals(userId)) {
            throw new RuntimeException("分类不存在或无权限删除系统分类");
        }
        this.removeById(categoryId);
    }
}