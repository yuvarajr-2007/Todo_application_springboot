package com.example.todo_java.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.todo_java.dto.todorequest;
import com.example.todo_java.model.todo_model;
import com.example.todo_java.services.todoservice;

import jakarta.validation.Valid;




@RestController //post,get,put,delete
//http /localhost: 8080/api/todo/
//http //localhost:8080/api/cart/
@RequestMapping("/api/todo")

public class Todocontroller {
    private final todoservice Todoservice;

    public Todocontroller(todoservice Todoservice){
        this.Todoservice=Todoservice;
    }

    @PostMapping("/posttodo")
    public ResponseEntity<todo_model>postTodo(@Valid @RequestBody todorequest request){
        todo_model todo=Todoservice.postTodo(request); //service

        return ResponseEntity.status(HttpStatus.CREATED).body(todo);

    }
    @GetMapping("/getalltodo")
    public ResponseEntity<List<todo_model>> getAllTodo(){
        return ResponseEntity.ok(
            Todoservice.getAllTodo());
    }

    @GetMapping("/gettodobyid/{id}")
    public ResponseEntity<todo_model>getTodoById( @PathVariable Long id){

        return ResponseEntity.ok(
            Todoservice.getTodoById(id));
    }
    @PutMapping("/updatetodo/{id}")
     public ResponseEntity<todo_model> updateTodo(@PathVariable Long id, @RequestBody todorequest request) {
         return ResponseEntity.ok(Todoservice.updateTodo(id,request));
        //TODO: process PUT request
        
        
    }
    @DeleteMapping("/deletetodo/{id}")
    public ResponseEntity<Void>  deletetodo(@PathVariable Long id){
        Todoservice.deletetodo(id);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("/page")
    public ResponseEntity<Page<todo_model>> pagination(
        @PageableDefault(page=0,size=5,sort="id",
        direction=Sort.Direction.ASC )Pageable pageable){
        return ResponseEntity.ok(Todoservice.pagination(pageable));
    }
    
    


    }




