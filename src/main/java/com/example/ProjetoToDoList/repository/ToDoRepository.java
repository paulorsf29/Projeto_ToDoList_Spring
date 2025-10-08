package com.example.ProjetoToDoList.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.ProjetoToDoList.entity.ToDoEntity;

public interface ToDoRepository extends JpaRepository<ToDoEntity, Long> {
    boolean existsByTitulo(String titulo);

    
}
