package com.example.todo_api.todo.dto;

import java.time.LocalDate;

import com.example.todo_api.todo.enums.Priority;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class TodoRequest {

    @NotBlank(message = "タイトルは必須です。")
    private String title;

    private String detail;
    @NotNull(message = "締切日は必須です")
    private LocalDate dueDate;

    private Priority priority;
    private boolean completed;
    
  
}   
