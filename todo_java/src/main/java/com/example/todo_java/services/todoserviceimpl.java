package com.example.todo_java.services;
import java.util.List;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.todo_java.dto.todorequest;
import com.example.todo_java.model.todo_model;
import com.example.todo_java.repository.todorepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Service
public class todoserviceimpl implements todoservice {
    private final todorepository todoRepository;

    public todoserviceimpl(todorepository todoRepository) {
        this.todoRepository = todoRepository;
    }

    @Override
    public todo_model postTodo(todorequest request) {
        todo_model todo = new todo_model();
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(Boolean.TRUE.equals(request.completed()));
        return todoRepository.save(todo);
    }

    @Override
    public List<todo_model> getAllTodo() {
        return todoRepository.findAll();
    }

    @Override
    @Cacheable(
        cacheNames = "TodobyId",
        key = "#p0"
    )
    public todo_model getTodoById(Long id) {
        return todoRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found"));
    }
    
    
   

    @Override
    @CacheEvict(cacheNames="updateTodobyId",key="#p0")
    public todo_model updateTodo(Long id, todorequest request) {
        todo_model todo = getTodoById(id);
        todo.setTitle(request.title());
        todo.setDescription(request.description());
        todo.setCompleted(request.completed() !=null && request.completed());   
         return todoRepository.save(todo);
    }

    @Override 
    @CacheEvict(cacheNames="deleteTodobyId",key="#p0")
    public void deletetodo(Long id){
        todo_model todo=getTodoById(id);
        todoRepository.delete(todo);
        

    }
    @Override
    public Page<todo_model> pagination(Pageable pageable){
        return todoRepository.findAll(pageable);
    }
               
    
        

    


          
    
        

    }



