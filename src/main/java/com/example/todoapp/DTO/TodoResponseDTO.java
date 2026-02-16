package com.example.todoapp.dto;

import java.time.LocalDateTime;

public record TodoResponseDto(
        String id,
        String title,
        String description,
        boolean completed,
        String userId,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}

