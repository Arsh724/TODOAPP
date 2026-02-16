package com.example.todoapp.service;

import com.example.todoapp.dto.TodoRequestDto;
import com.example.todoapp.dto.TodoResponseDto;
import com.example.todoapp.model.TodoModel;
import com.example.todoapp.repository.TodoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class TodoService {
    private final TodoRepository todoRepository;

    private static TodoResponseDto toResponse(TodoModel model) {
        return new TodoResponseDto(
                model.getId(),
                model.getTitle(),
                model.getDescription(),
                model.isCompleted(),
                model.getUserId(),
                model.getCreatedAt(),
                model.getUpdatedAt()
        );
    }

    // Create
    public TodoResponseDto createTodo(TodoRequestDto req) {
        TodoModel model = new TodoModel();
        model.setTitle(req.getTitle());
        model.setDescription(req.getDescription());
        model.setUserId(req.getUserId());
        model.setCompleted(false);
        model.setCreatedAt(LocalDateTime.now());
        model.setUpdatedAt(LocalDateTime.now());
        return toResponse(todoRepository.save(model));
    }

    // Read - Get all todos for a user
    public List<TodoResponseDto> getAllTodosByUserId(String userId) {
        return todoRepository.findByUserId(userId).stream()
                .map(TodoService::toResponse)
                .toList();
    }

    // Read - Get a single todo by ID
    public Optional<TodoResponseDto> getTodoById(String id) {
        return todoRepository.findById(id).map(TodoService::toResponse);
    }

    // Read - Get todos by completion status
    public List<TodoResponseDto> getTodosByStatus(String userId, boolean completed) {
        return todoRepository.findByUserIdAndCompleted(userId, completed).stream()
                .map(TodoService::toResponse)
                .toList();
    }

    // Update
    public TodoResponseDto updateTodo(String id, TodoRequestDto updatedTodo) {
        return todoRepository.findById(id)
                .map(todo -> {
                    if (updatedTodo.getTitle() != null) {
                        todo.setTitle(updatedTodo.getTitle());
                    }
                    if (updatedTodo.getDescription() != null) {
                        todo.setDescription(updatedTodo.getDescription());
                    }
                    if (updatedTodo.getCompleted() != null) {
                        todo.setCompleted(updatedTodo.getCompleted());
                    }
                    todo.setUpdatedAt(LocalDateTime.now());
                    return toResponse(todoRepository.save(todo));
                })
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
    }

    // Update - Toggle completion status
    public TodoResponseDto toggleTodoCompletion(String id) {
        return todoRepository.findById(id)
                .map(todo -> {
                    todo.setCompleted(!todo.isCompleted());
                    todo.setUpdatedAt(LocalDateTime.now());
                    return toResponse(todoRepository.save(todo));
                })
                .orElseThrow(() -> new RuntimeException("Todo not found with id: " + id));
    }

    // Delete
    public void deleteTodo(String id) {
        if (!todoRepository.existsById(id)) {
            throw new RuntimeException("Todo not found with id: " + id);
        }
        todoRepository.deleteById(id);
    }

    public void deleteAllTodosByUserId(String userId) {
        todoRepository.deleteByUserId(userId);
    }

    public boolean todoExists(String id) {
        return todoRepository.existsById(id);
    }
}
