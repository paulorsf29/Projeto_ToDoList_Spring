package com.example.ProjetoToDoList.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.ProjetoToDoList.entity.ToDoEntity;
import com.example.ProjetoToDoList.repository.ToDoRepository;

@Service
public class TodoServiceImp implements TodoService{
    private final ToDoRepository toDoRepository;

    public TodoServiceImp(ToDoRepository toDoRepository){
        this.toDoRepository = toDoRepository;
    }

    @Override
    public List<ToDoEntity> findAll() {
        return toDoRepository.findAll();
    }
    @Override
    public Optional<ToDoEntity> findById(Long id) {
        return toDoRepository.findById(id);
    }
    @Override
    public ToDoEntity save(ToDoEntity toDoEntity){
        return toDoRepository.save(toDoEntity);
    }
    @Override
    public ToDoEntity update(Long id, ToDoEntity toDoEntity){
        ToDoEntity existingTodo = toDoRepository.findById(id).orElseThrow(() -> new RuntimeException("tarefa não encontrada"+id));
        existingTodo.setTitulo(toDoEntity.getTitulo());
        existingTodo.setDescricao(toDoEntity.getDescricao());
        existingTodo.setAtivo(toDoEntity.isAtivo());

        return toDoRepository.save(existingTodo);
    }
    @Override
    public void deleteByID(Long id){
        toDoRepository.deleteById(id);
    }
    @Override
    public boolean existsByTitulo(String titulo){
        return toDoRepository.existsByTitulo(titulo);
    }
}
