package com.example.todo_api.common.advice;

import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import com.example.todo_api.common.response.ApiErrorResponse;
import com.example.todo_api.todo.businessexception.BadRequestException;
import com.example.todo_api.todo.businessexception.TodoNotFoundException;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    //dtoのバリデーションエラー
    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request) {

        Map<String, String> errors = new HashMap<>();

        for (FieldError error : ex.getBindingResult().getFieldErrors()) {
            errors.put(error.getField(), error.getDefaultMessage());
        }
        return new ApiErrorResponse(
            LocalDateTime.now(),
            400,
            "Validation Failed",
            //エラー発生パス
            request.getRequestURI(),
            errors
        );
    }
    //domainのバリデーションエラー
    @ExceptionHandler(BadRequestException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse handleBadRequestException(BadRequestException ex, HttpServletRequest request) {
        return new ApiErrorResponse(
            LocalDateTime.now(),
            400,
            ex.getMessage(),
            request.getRequestURI(),
            null
        );
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ApiErrorResponse handleHttpMessageNotReadable(
            HttpMessageNotReadableException ex,
            HttpServletRequest request) {

        return new ApiErrorResponse(
            LocalDateTime.now(),
            400,
            "priority は HIGH / MEDIUM / LOW を指定してください",
            request.getRequestURI(),
            null
    );
}

    //TodoNotFoundException
    @ExceptionHandler(TodoNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public ApiErrorResponse handleTodoNotFoundException(TodoNotFoundException ex, HttpServletRequest request) {
        return new ApiErrorResponse(
            LocalDateTime.now(),
            404,
            //エラーメッセージ
            ex.getMessage(),
            request.getRequestURI(),
            null
        );
    }

    //その他の例外
    @ExceptionHandler(Exception.class)  
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse handleAllExceptions(Exception ex, HttpServletRequest request) {
        return new ApiErrorResponse(
            LocalDateTime.now(),
            500,
            "Internal Server Error",
            request.getRequestURI(),
            null
        );
    }

}
