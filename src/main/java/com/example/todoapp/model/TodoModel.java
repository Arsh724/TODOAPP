package com.example.todoapp.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "todos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TodoModel {
    @Id
    private String id;
    private String title;
    private String description;
    private boolean completed;
    private String userId;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
