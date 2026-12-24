package com.example.todo_java.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.todo_java.model.todo_model;


public interface todorepository extends JpaRepository<todo_model,Long>{
    //save 
    //getbyId
    //findall
    //deletebyId

}
