package com.spring.security.todoapp.service;

import com.spring.security.todoapp.dto.request.RequestToDoApp;
import com.spring.security.todoapp.dto.response.ToDoAppResponse;

import java.util.List;

public interface ToDoService {

      void deleteToDo(Long id);
      ToDoAppResponse getById(Long id);
      void createToDo(RequestToDoApp requestToDoApp);
      List<ToDoAppResponse> getAllToDos();
}
