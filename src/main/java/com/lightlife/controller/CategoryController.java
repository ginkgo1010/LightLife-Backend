package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.Category;
import com.lightlife.service.CategoryService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/category")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/list")
    public Result<List<Category>> getCategoryList(@RequestParam(required = false) Integer type,
                                                   HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<Category> list = categoryService.getCategoryList(userId, type);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Void> addCategory(@RequestBody Category category, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            categoryService.addCategory(userId, category);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteCategory(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            categoryService.deleteCategory(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}