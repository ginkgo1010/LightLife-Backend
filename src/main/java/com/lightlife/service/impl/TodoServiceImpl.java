package com.lightlife.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.lightlife.entity.Todo;
import com.lightlife.mapper.TodoMapper;
import com.lightlife.service.TodoService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoServiceImpl extends ServiceImpl<TodoMapper, Todo> implements TodoService {

    @Override
    public List<Todo> getTodoList(Long userId) {
        LambdaQueryWrapper<Todo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Todo::getUserId, userId);
        wrapper.orderByAsc(Todo::getDeadline, Todo::getCreateTime);
        return this.list(wrapper);
    }

    @Override
    public void addTodo(Long userId, Todo todo) {
        todo.setUserId(userId);
        if (todo.getIsCompleted() == null) {
            todo.setIsCompleted(0);
        }
        if (todo.getReminder() == null) {
            todo.setReminder(0);
        }
        if (todo.getRepeatType() == null) {
            todo.setRepeatType("none");
        }
        this.save(todo);
    }

    @Override
    public void updateTodo(Long userId, Todo todo) {
        LambdaQueryWrapper<Todo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Todo::getId, todo.getId())
               .eq(Todo::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("待办不存在或无权限");
        }

        this.updateById(todo);
    }

    @Override
    public void deleteTodo(Long userId, Long todoId) {
        LambdaQueryWrapper<Todo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Todo::getId, todoId)
               .eq(Todo::getUserId, userId);

        if (this.count(wrapper) == 0) {
            throw new RuntimeException("待办不存在或无权限");
        }

        this.removeById(todoId);
    }

    @Override
    public void completeTodo(Long userId, Long todoId) {
        LambdaQueryWrapper<Todo> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Todo::getId, todoId)
               .eq(Todo::getUserId, userId);

        Todo todo = this.getOne(wrapper);
        if (todo == null) {
            throw new RuntimeException("待办不存在或无权限");
        }

        todo.setIsCompleted(todo.getIsCompleted() == 1 ? 0 : 1);
        this.updateById(todo);
    }
}