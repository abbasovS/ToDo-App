package com.spring.security.todoapp.repository;

import com.spring.security.todoapp.entity.TodoEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoRepository extends JpaRepository<TodoEntity,Long> {

}
