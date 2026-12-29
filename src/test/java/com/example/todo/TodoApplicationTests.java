package com.example.todo;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

import com.example.todo.controller.TodoController;
import com.example.todo.dto.TodoRequest;
import com.example.todo.repository.TodoRepository;
import com.example.todo.service.TodoService;

@SpringBootTest
class TodoApplicationTests {

	@Autowired
	private TodoRepository todoRepository;

	@Autowired
	private TodoService todoService;

	@BeforeEach
	void clearTodos() {
		todoRepository.deleteAll();
	}

	@Test
	void contextLoads() {
	}

	@Test
	void filtersTodosByCompletionStatus() {
		todoService.postTodo(new TodoRequest("Open", null, false));
		todoService.postTodo(new TodoRequest("Done", null, true));

		TodoController controller = new TodoController(todoService);

		assertThat(controller.getAllTodos(true))
				.extracting(todo -> todo.getTitle())
				.containsExactly("Done");
		assertThat(controller.getAllTodos(false))
				.extracting(todo -> todo.getTitle())
				.containsExactly("Open");
		assertThat(controller.getAllTodos(null)).hasSize(2);
	}
}
