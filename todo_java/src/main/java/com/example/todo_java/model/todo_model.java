package com.example.todo_java.model;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.annotation.Generated;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name="todo")
public class todo_model implements Serializable{

    private static final long serialCode=1l;
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private long id;


    @Column(nullable = false)
    private String title;


    @Column(columnDefinition="Text")
    private String description;

    @Column(nullable=false)
    private boolean completed=false;

    private LocalDateTime createAt;

    private LocalDateTime updateAt;
    
    @PrePersist
    public void  createAt(){
        createAt=LocalDateTime.now();
        updateAt=createAt;
    }

    @PreUpdate
    protected void updateAt(){
        updateAt=LocalDateTime.now();
        
    }



    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    public LocalDateTime getCreateAt() {
        return createAt;
    }

    public void setCreateAt(LocalDateTime createAt) {
        this.createAt = createAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updateAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updateAt = updatedAt;
    }



}
