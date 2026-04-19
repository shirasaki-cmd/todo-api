package com.example.todo_api.todo.domain;

import org.springframework.stereotype.Component;

import com.example.todo_api.todo.businessexception.BadRequestException;
import com.example.todo_api.todo.dto.TodoRequest;

import java.time.LocalDate;

@Component
public class TodoDomain {

    public void validateCreate(TodoRequest request) {
        validateTitle(request.getTitle());
        validateDetail(request.getDetail());
        validateDueDate(request.getDueDate());
    }   

    public void validateUpdate(TodoRequest request) {
        validateTitle(request.getTitle());
        validateDetail(request.getDetail());
        validateDueDate(request.getDueDate());
    }   
    

    public void validateTitle(String title) {

        if (title.length() > 20) {
            throw new BadRequestException("タイトル20文字以内にしてください");
        }
    }

    public void validateDetail(String detail) {

        if (detail != null && detail.length() > 100) {
            throw new BadRequestException("詳細は100文字以内です");
        }
    }

    public void validateDueDate(LocalDate dueDate) {
        if (dueDate.isBefore(LocalDate.now())) {
            throw new BadRequestException("締切日は今日以降にしてください");
        }
    }
}

