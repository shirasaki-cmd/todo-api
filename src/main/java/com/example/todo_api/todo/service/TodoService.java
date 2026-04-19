package com.example.todo_api.todo.service;

import com.example.todo_api.todo.businessexception.TodoNotFoundException;
import com.example.todo_api.todo.domain.TodoDomain;
import com.example.todo_api.todo.dto.TodoRequest;
import com.example.todo_api.todo.dto.TodoResponse;
import com.example.todo_api.todo.entity.TodoEntity;
import com.example.todo_api.todo.mapper.TodoMapper;
import com.example.todo_api.todo.repository.TodoRepository;

import lombok.RequiredArgsConstructor;

import com.example.todo_api.todo.repository.TodoHistoryRepository;
import com.example.todo_api.todo.entity.TodoHistoryEntity;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@RequiredArgsConstructor
@Service
@Transactional
public class TodoService {
    private final TodoRepository todoRepository;
    private final TodoDomain todoDomain;
    private final TodoMapper todoMapper;
    private final TodoHistoryRepository historyRepository;

    // public TodoService(
    //     TodoRepository todoRepository, 
    //     TodoDomain todoDomain, 
    //     TodoMapper todoMapper, 
    //     TodoHistoryRepository historyRepository) {

    //     this.todoRepository = todoRepository;
    //     this.todoDomain = todoDomain;
    //     this.todoMapper = todoMapper;
    //     this.historyRepository = historyRepository;
    // }

    @Transactional(readOnly = true)
    public List<TodoResponse> getAll() {
        return todoRepository.findAll().stream()
            .map(todoMapper::toResponse)
            .toList();
    }

    public TodoResponse createTodo(TodoRequest request) {

        todoDomain.validateCreate(request);


        TodoEntity todo = todoMapper.toEntity(request);

        TodoEntity saved = todoRepository.save(todo);

        return todoMapper.toResponse(saved);
    }

    public TodoResponse updateTodo(Long id, TodoRequest request) {
        
        TodoEntity todo = todoRepository.findById(id)
            .orElseThrow(() -> new TodoNotFoundException("Todo id not found"));
        
        //undo用の履歴保存
        historyRepository.save(todoMapper.toHistory(todo, "UPDATE"));

        todoDomain.validateUpdate(request);

        todoMapper.updateEntityFromRequest(request, todo);

        TodoEntity updated = todoRepository.save(todo);

        return todoMapper.toResponse(updated);
    }

    public void deleteTodo(Long id) {
        
        TodoEntity todo = todoRepository.findById(id)
            .orElseThrow(() -> new TodoNotFoundException("Todo id not found"));

        //undo用の履歴保存
        historyRepository.save(todoMapper.toHistory(todo, "DELETE"));

        todoRepository.deleteById(id);
    }

    public void deleteCompleted() {

        List<TodoEntity> completed =
            todoRepository.findByCompletedTrue();

        completed.forEach(todo ->
            historyRepository.save(
                todoMapper.toHistory(todo, "DELETE_COMPLETED")
            )
        );

        todoRepository.deleteByCompletedTrue();
    }

    public void deleteAll() {

        List<TodoEntity> todos =
            todoRepository.findAll();

        todos.forEach(todo ->
            historyRepository.save(
                todoMapper.toHistory(todo, "DELETE_ALL")
            )
        );

        todoRepository.deleteAll();
    }

    public void deleteBatch(List<Long> ids) {
        List<TodoEntity> todos = todoRepository.findAllById(ids);
        todos.forEach(todo ->
            historyRepository.save(
                todoMapper.toHistory(todo, "DELETE_BATCH")
            )
        );
        todoRepository.deleteAllById(ids);
    }

    @Transactional
    public TodoResponse undo(Long id) {
        TodoHistoryEntity history = historyRepository.findTopByTodoIdOrderByCreatedAtDesc(id)
            .orElseThrow(() -> new TodoNotFoundException("Undo history not found"));

        TodoEntity todo = new TodoEntity();
        todo.setTitle(history.getTitle());
        todo.setDetail(history.getDetail());
        todo.setCompleted(history.isCompleted());
        todo.setPriority(history.getPriority());
        todo.setDueDate(history.getDueDate());

        TodoEntity saved = todoRepository.save(todo);

        return todoMapper.toResponse(saved);
    }
}
