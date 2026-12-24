package com.example.todo_java.dto;
import jakarta.validation.constraints.NotBlank;
public record todorequest(
    @NotBlank(message="Title is empty")
    String title,
    String description,
    Boolean completed){

}
