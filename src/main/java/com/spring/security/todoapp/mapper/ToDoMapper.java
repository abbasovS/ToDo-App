package com.spring.security.todoapp.mapper;

import com.spring.security.todoapp.dto.request.RequestToDoApp;
import com.spring.security.todoapp.dto.response.ToDoAppResponse;
import com.spring.security.todoapp.entity.TodoEntity;

public class ToDoMapper {

    public static TodoEntity todoEntity(RequestToDoApp requestToDoApp) {
        return TodoEntity.builder()
            .id(requestToDoApp.getId())
            .title(requestToDoApp.getTitle())
            .build();
    }


    public static ToDoAppResponse toDoAppResponse(TodoEntity todoEntity) {
        return ToDoAppResponse.builder()
            .completed(true)
            .title(todoEntity.getTitle())
            .build();
    }
}
