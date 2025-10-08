package com.example.ProjetoToDoList.Controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.ProjetoToDoList.entity.ToDoEntity;
import com.example.ProjetoToDoList.service.TodoService;

@Controller
@RequestMapping("/api/todo")
public class ControllerTodo {
    private final TodoService todoService;

    public ControllerTodo(TodoService todoService){
        this.todoService = todoService;
    }

    @GetMapping("/{id}")
    public List<ToDoEntity> getAllTodo(){
        return todoService.findAll();
    }
    @PostMapping
    public ResponseEntity<ToDoEntity> createTodo(@RequestBody ToDoEntity todo) {
        ToDoEntity savedTodo = todoService.save(todo);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTodo);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<ToDoEntity> updateTodo(@PathVariable Long id, 
                                               @RequestBody ToDoEntity todoDetails) {
        try {
            ToDoEntity updatedTodo = todoService.update(id, todoDetails);
            return ResponseEntity.ok(updatedTodo);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTodo(@PathVariable Long id) {
        todoService.deleteByID(id);
        return ResponseEntity.noContent().build();
    }
}
