package com.lightlife.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.lightlife.entity.Todo;

import java.util.List;

public interface TodoService extends IService<Todo> {
    List<Todo> getTodoList(Long userId);
    void addTodo(Long userId, Todo todo);
    void updateTodo(Long userId, Todo todo);
    void deleteTodo(Long userId, Long todoId);
    void completeTodo(Long userId, Long todoId);
}