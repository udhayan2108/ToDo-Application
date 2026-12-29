package com.example.todo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo.model.TodoModel;

public interface TodoRepository extends JpaRepository<TodoModel, Long> {
    List<TodoModel> findByCompletef(boolean completed);
}
