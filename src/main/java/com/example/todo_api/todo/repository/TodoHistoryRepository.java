package com.example.todo_api.todo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo_api.todo.entity.TodoHistoryEntity;
import java.util.Optional;

public interface TodoHistoryRepository extends JpaRepository<TodoHistoryEntity, Long> {
    Optional<TodoHistoryEntity> 
    findTopByTodoIdOrderByCreatedAtDesc(Long todoId);
    
    
} 