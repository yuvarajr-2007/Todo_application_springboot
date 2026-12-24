package com.example.todo_java.services;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.todo_java.dto.todorequest;
import com.example.todo_java.model.todo_model;

public interface todoservice {
    //crud
    //create
    todo_model postTodo(todorequest request);
    //read
    List<todo_model> getAllTodo();

    todo_model getTodoById(Long id);
    //
    todo_model updateTodo(Long id,todorequest request);

    void deletetodo(Long id);

    Page<todo_model> pagination(Pageable pageable);



}
