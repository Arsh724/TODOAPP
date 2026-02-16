package com.example.todoapp.dto;

public class TodoRequestDto {
    private String title;
    private String description;
    private String userId;
    private Boolean completed;

    public TodoRequestDto() {}

    public TodoRequestDto(String title, String description, String userId, Boolean completed) {
        this.title = title;
        this.description = description;
        this.userId = userId;
        this.completed = completed;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Boolean getCompleted() {
        return completed;
    }

    public void setCompleted(Boolean completed) {
        this.completed = completed;
    }
}

