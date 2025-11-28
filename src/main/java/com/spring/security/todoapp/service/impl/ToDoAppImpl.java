package com.spring.security.todoapp.service.impl;

import com.spring.security.todoapp.dto.request.RequestToDoApp;
import com.spring.security.todoapp.dto.response.ToDoAppResponse;
import com.spring.security.todoapp.entity.TodoEntity;
import com.spring.security.todoapp.mapper.ToDoMapper;
import com.spring.security.todoapp.repository.ToDoRepository;
import com.spring.security.todoapp.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ToDoAppImpl implements ToDoService {

  private final ToDoRepository toDoRepository;
    @Override
    public void deleteToDo(Long id) {
        TodoEntity found = toDoRepository.findById(id).orElseThrow(() -> new RuntimeException("Not Found"));
        toDoRepository.delete(found);
    }

    @Override
    public ToDoAppResponse getById(Long id) {
        TodoEntity notFound = toDoRepository.findById(id).orElseThrow(() -> new RuntimeException("Not Found"));

      return  ToDoMapper.toDoAppResponse(notFound);
    }

    @Override
    public List<ToDoAppResponse> getAllToDos() {
        return toDoRepository.findAll().stream().map(ToDoMapper::toDoAppResponse).collect(Collectors.toList());
    }

    @Override
    public void createToDo(RequestToDoApp requestToDoApp) {
        TodoEntity todoEntity = ToDoMapper.todoEntity(requestToDoApp);
        toDoRepository.save(todoEntity);

    }
}
