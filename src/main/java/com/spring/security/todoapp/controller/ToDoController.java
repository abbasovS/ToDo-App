package com.spring.security.todoapp.controller;
import com.spring.security.todoapp.dto.request.RequestToDoApp;
import com.spring.security.todoapp.dto.response.ToDoAppResponse;
import com.spring.security.todoapp.service.ToDoService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping
public class ToDoController {
    private final ToDoService toDoService;


    @DeleteMapping("{id}")
    public void deleteToDo(@PathVariable Long id){
        toDoService.deleteToDo(id);
    }
    @GetMapping("{id}")
    public ToDoAppResponse getById(  @PathVariable Long id){
        return toDoService.getById(id);
}

@GetMapping
    public List<ToDoAppResponse> getAllToDos(){
        return toDoService.getAllToDos();
}

@PostMapping
public void createToDo(@RequestBody RequestToDoApp requestToDoApp){
        toDoService.createToDo(requestToDoApp);
}
}
