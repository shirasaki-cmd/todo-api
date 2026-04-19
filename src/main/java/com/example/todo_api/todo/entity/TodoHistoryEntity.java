package com.example.todo_api.todo.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.EnumType;
import com.example.todo_api.todo.enums.Priority;

import lombok.Data;

@Data
@Entity
public class TodoHistoryEntity {
    

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long todoId;

    private String title;
    private String detail;
    private boolean completed;

    @Enumerated(EnumType.STRING)
    private Priority priority;

    private LocalDate dueDate;

    private String action; // UPDATE DELETE

    private LocalDateTime createdAt;
}

