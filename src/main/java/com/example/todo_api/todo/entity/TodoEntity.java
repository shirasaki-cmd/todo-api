package com.example.todo_api.todo.entity;

import com.example.todo_api.todo.enums.Priority;

import java.time.LocalDate;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class TodoEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    @Column(length = 500)
    private String detail;
    private LocalDate dueDate;

    @Enumerated(EnumType.STRING)
    private Priority priority;
    private boolean completed;
    
}


//     public Long getId() {
//         return id;
//     }
//     public void setId(Long id) {
//         this.id = id;
//     }

//     public String getTitle() {
//         return title;
//     }
//     public void setTitle(String title) {
//         this.title = title;
//     }

//     public String getDetail() {
//         return detail;
//     }
//     public void setDetail(String detail) {
//         this.detail = detail;
//     }

//     public LocalDate getDueDate() {
//         return dueDate;
//     }
//     public void setDueDate(LocalDate dueDate) {
//         this.dueDate = dueDate;
//     }

//     public Priority getPriority() {
//         return priority;
//     }
//     public void setPriority(Priority priority) {
//         this.priority = priority;
//     }

//     public boolean isCompleted() {
//         return completed;
//     }
//     public void setCompleted(boolean completed) {
//         this.completed = completed;
//     }

