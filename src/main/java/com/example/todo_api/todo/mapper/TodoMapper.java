package com.example.todo_api.todo.mapper;


import java.time.LocalDateTime;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import com.example.todo_api.todo.dto.TodoRequest;
import com.example.todo_api.todo.dto.TodoResponse;
import com.example.todo_api.todo.entity.TodoEntity;
import com.example.todo_api.todo.entity.TodoHistoryEntity;
import com.example.todo_api.todo.dto.TodoPatchRequest;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface TodoMapper {
    TodoResponse toResponse(TodoEntity entity);

    @Mapping(target = "id", ignore = true)
    TodoEntity toEntity(TodoRequest request);

    @Mapping(source = "todoId", target = "id")
    TodoEntity historyToEntity(TodoHistoryEntity history);
    
    @Mapping(target = "id", ignore = true)
    void updateEntityFromRequest(
        TodoRequest request,
        @MappingTarget TodoEntity entity
    );

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true)
    void patchFromRequest(
        TodoPatchRequest request,
        @MappingTarget TodoEntity entity
    );


    default TodoHistoryEntity toHistory(
            TodoEntity todo,
            String action) {

        TodoHistoryEntity h = new TodoHistoryEntity();

        h.setTodoId(todo.getId());
        h.setTitle(todo.getTitle());
        h.setDetail(todo.getDetail());
        h.setCompleted(todo.isCompleted());
        h.setPriority(todo.getPriority());
        h.setDueDate(todo.getDueDate());

        h.setAction(action);
        h.setCreatedAt(LocalDateTime.now());

        return h;
    }
}


    


// @Component
// public class TodoMapper {

//     public TodoResponse toResponse(TodoEntity todo) {
//         return new TodoResponse(
//             todo.getId(),
//             todo.getTitle(),
//             todo.getDetail(),
//             todo.getDueDate(),
//             todo.getPriority(),
//             todo.isCompleted()
//         );
//     }
// }