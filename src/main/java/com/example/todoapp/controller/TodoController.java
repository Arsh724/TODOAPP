package com.example.todoapp.controller;

import com.example.todoapp.dto.TodoRequestDto;
import com.example.todoapp.dto.TodoResponseDto;
import com.example.todoapp.service.TodoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
@RequiredArgsConstructor
public class TodoController {
    private final TodoService todoService;

    // Create - POST
    @PostMapping
    public ResponseEntity<TodoResponseDto> createTodo(@RequestBody TodoRequestDto todo) {
        TodoResponseDto createdTodo = todoService.createTodo(todo);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTodo);
    }

    // Read - GET
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<TodoResponseDto>> getAllTodosByUserId(@PathVariable String userId) {
        List<TodoResponseDto> todos = todoService.getAllTodosByUserId(userId);
        return ResponseEntity.ok(todos);
    }

    // Read - GET
    @GetMapping("/{id}")
    public ResponseEntity<TodoResponseDto> getTodoById(@PathVariable String id) {
        return todoService.getTodoById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Read - GET
    @GetMapping("/user/{userId}/status/{completed}")
    public ResponseEntity<List<TodoResponseDto>> getTodosByStatus(
            @PathVariable String userId,
            @PathVariable boolean completed) {
        List<TodoResponseDto> todos = todoService.getTodosByStatus(userId, completed);
        return ResponseEntity.ok(todos);
    }

    // Update - PUT
    @PutMapping("/{id}")
    public ResponseEntity<TodoResponseDto> updateTodo(
            @PathVariable String id,
            @RequestBody TodoRequestDto updatedTodo) {
        try {
            TodoResponseDto todo = todoService.updateTodo(id, updatedTodo);
            return ResponseEntity.ok(todo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Update - PATCH
    @PatchMapping("/{id}/toggle")
    public ResponseEntity<TodoResponseDto> toggleTodoCompletion(@PathVariable String id) {
        try {
            TodoResponseDto todo = todoService.toggleTodoCompletion(id);
            return ResponseEntity.ok(todo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete - DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable String id) {
        try {
            todoService.deleteTodo(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Delete - DELETE
    @DeleteMapping("/user/{userId}")
    public ResponseEntity<Void> deleteAllTodosByUserId(@PathVariable String userId) {
        todoService.deleteAllTodosByUserId(userId);
        return ResponseEntity.noContent().build();
    }
}
