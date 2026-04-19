package com.example.todo_api.todo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.todo_api.todo.entity.TodoEntity;

import java.util.List;


public interface TodoRepository extends JpaRepository<TodoEntity, Long> {
    void deleteByCompletedTrue();
    List<TodoEntity> findByCompletedTrue();
}
