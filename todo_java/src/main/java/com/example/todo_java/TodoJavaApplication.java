package com.example.todo_java;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;


@SpringBootApplication
@EnableCaching
public class TodoJavaApplication {

	public static void main(String[] args) {
		SpringApplication.run(TodoJavaApplication.class, args);
	}

}
