package com.example.todo_api.todo.dto;

import java.time.LocalDate;
import com.example.todo_api.todo.enums.Priority;
import lombok.Data;

@Data
public class TodoPatchRequest {
    private String title;
    private String detail;
    private LocalDate dueDate;
    private Priority priority;
    private Boolean completed;
}
