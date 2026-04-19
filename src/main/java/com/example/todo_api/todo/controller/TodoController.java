package com.example.todo_api.todo.controller;

import com.example.todo_api.todo.dto.TodoRequest;
import com.example.todo_api.todo.dto.TodoResponse;
import com.example.todo_api.todo.service.TodoService;
import com.example.todo_api.common.response.ApiResponse;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {

    private final TodoService todoService;

    public TodoController(TodoService todoService) {
        this.todoService = todoService;
    }

    @GetMapping
    public ApiResponse<List<TodoResponse>> getAllTodos() {
        return new ApiResponse<>(200, "取得成功", todoService.getAll());
    }

    @PostMapping
    public ApiResponse<TodoResponse> createTodo(
            @Valid @RequestBody TodoRequest request) {

        return new ApiResponse<>(
            201,
            "作成成功",
            todoService.createTodo(request)
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<TodoResponse> updateTodo(
            @PathVariable Long id,
            @Valid @RequestBody TodoRequest request) {

        return new ApiResponse<>(
            200,
            "更新成功",
            todoService.updateTodo(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteTodo(
            @PathVariable Long id) {

        todoService.deleteTodo(id);

        return new ApiResponse<>(200, "削除成功", null);
    }

    @DeleteMapping("/completed")
    public ApiResponse<Void> deleteCompleted() {
    todoService.deleteCompleted();
    return new ApiResponse<>(200, "完了済み削除成功", null);
    }

    @DeleteMapping("/all")
    public ApiResponse<Void> deleteAll() {
    todoService.deleteAll();
    return new ApiResponse<>(200, "全削除成功", null);
    }

    @DeleteMapping("/batch")
    public ApiResponse<Void> deleteBatch(@RequestParam List<Long> ids) {
    todoService.deleteBatch(ids);
    return new ApiResponse<>(200, "複数削除成功", null);
    }

    @PostMapping("/{id}/undo")
public ApiResponse<TodoResponse> undo(
    @PathVariable Long id
) {
    return new ApiResponse<>(
        200,
        "復元成功",
        todoService.undo(id)
    );
}
    
}
