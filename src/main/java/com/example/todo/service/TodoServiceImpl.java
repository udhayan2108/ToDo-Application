package com.example.todo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.todo.dto.TodoRequest;
import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;

@Service
public class TodoServiceImpl implements TodoService {
    private final TodoRepository todoRepository;

    public TodoServiceImpl(TodoRepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public TodoModel postTodo(TodoRequest request) {
        TodoModel todo = new TodoModel();
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompletef(request.completed() != null && request.completed());
        return todoRepository.save(todo);
    }

    @Override
    public List<TodoModel> getAllTodo() {
        return todoRepository.findAll();
    }

    @Override
    public List<TodoModel> getTodosByCompletion(boolean completed) {
        return todoRepository.findByCompletef(completed);
    }

    @Override
    public TodoModel getTodoById(Long id) {
        return todoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Todo not found with id: " + id));
    }

    @Override
    public TodoModel updateTodo(Long id, TodoRequest request) {
        TodoModel todo = getTodoById(id);
        if (request.title() != null) {
            todo.setTitle(request.title());
        }
        if (request.description() != null) {
            todo.setDescription(request.description());
        }
        if (request.completed() != null) {
            todo.setCompletef(request.completed());
        }
        return todoRepository.save(todo);
    }

    @Override
    public void deleteTodo(Long id) {
        if (!todoRepository.existsById(id)) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Todo not found with id: " + id);
        }
        todoRepository.deleteById(id);
    }
}
