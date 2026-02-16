package com.example.todoapp.repository;


import com.example.todoapp.model.TodoModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoRepository extends MongoRepository<TodoModel, String> {
    List<TodoModel> findByUserId(String userId);
    List<TodoModel> findByUserIdAndCompleted(String userId, boolean completed);
    void deleteByUserId(String userId);
}
