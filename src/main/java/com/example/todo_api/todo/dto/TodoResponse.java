package com.example.todo_api.todo.dto;

import java.time.LocalDate;

import com.example.todo_api.todo.enums.Priority;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class TodoResponse {

    private Long id;
    private String title;
    private String detail;
    private LocalDate dueDate;

    private Priority priority;
    private boolean completed;
}