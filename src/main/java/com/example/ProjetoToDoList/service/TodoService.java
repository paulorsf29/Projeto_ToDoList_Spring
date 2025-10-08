package com.example.ProjetoToDoList.service;

import java.util.List;
import java.util.Optional;


import com.example.ProjetoToDoList.entity.ToDoEntity;

public interface TodoService {
    List<ToDoEntity> findAll();
    Optional<ToDoEntity> findById(Long id);
    ToDoEntity save(ToDoEntity toDoEntity);
    ToDoEntity update(Long id, ToDoEntity toDoEntity);
    void deleteByID(Long id);
    boolean existsByTitulo(String titulo);
}
