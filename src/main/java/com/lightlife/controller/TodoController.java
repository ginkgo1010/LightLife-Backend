package com.lightlife.controller;

import com.lightlife.common.Result;
import com.lightlife.entity.Todo;
import com.lightlife.service.TodoService;
import javax.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todo")
public class TodoController {

    @Autowired
    private TodoService todoService;

    @GetMapping("/list")
    public Result<List<Todo>> getTodoList(HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            List<Todo> list = todoService.getTodoList(userId);
            return Result.success(list);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PostMapping
    public Result<Void> addTodo(@RequestBody Todo todo, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            todoService.addTodo(userId, todo);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping
    public Result<Void> updateTodo(@RequestBody Todo todo, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            todoService.updateTodo(userId, todo);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @PutMapping("/complete/{id}")
    public Result<Void> completeTodo(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            todoService.completeTodo(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteTodo(@PathVariable Long id, HttpServletRequest request) {
        try {
            Long userId = (Long) request.getAttribute("userId");
            todoService.deleteTodo(userId, id);
            return Result.success();
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}