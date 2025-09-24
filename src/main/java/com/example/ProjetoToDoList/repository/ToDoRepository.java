package com.example.ProjetoToDoList.repository;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ToDoRepository extends JpaRepository<ToDoRepository, Long> {
    boolean existsByTitulo(String titulo);
    
}
