package com.example.todo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.service.TodoService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.RequestParam;


@SuppressWarnings("unused")
@RestController
@RequestMapping({"/api/todos", "/todos"})
public class TodoController {
    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TodoModel createTodo(@Valid @RequestBody TodoRequest request) {
        return todoService.postTodo(request);
    }

    @GetMapping
    public List<TodoModel> getAllTodos(@RequestParam(required = false) Boolean completed) {
        return completed == null
                ? todoService.getAllTodo()
                : todoService.getTodosByCompletion(completed);
    }

    @GetMapping("/{id}")
    public TodoModel getTodoById(@PathVariable Long id) {
        return todoService.getTodoById(id);
    }

    @PutMapping("/{id}")
    public TodoModel updateTodo(@PathVariable Long id,
                                @Valid @RequestBody TodoRequest request) {
        return todoService.updateTodo(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteTodo(@PathVariable Long id) {
        todoService.deleteTodo(id);
    }

    @GetMapping("/gettodobyid/{id}")
    public ResponseEntity<TodoModel> getTodoById1(@PathVariable Long id) {
        return ResponseEntity.ok(todoService.getTodoById(id));
    }
    
}
