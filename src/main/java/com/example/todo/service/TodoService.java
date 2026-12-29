package com.example.todo.service;

import java.util.List;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;

public interface TodoService {
    //create
    TodoModel postTodo(TodoRequest request);

    //read
    List<TodoModel> getAllTodo();

    List<TodoModel> getTodosByCompletion(boolean completed);
    
    TodoModel getTodoById(Long id);

    TodoModel updateTodo(Long id, TodoRequest request);

    void deleteTodo(Long id);
}
