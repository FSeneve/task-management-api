package com.digisene.taskmanagement.controller;

import com.digisene.taskmanagement.dto.ApiResponse;
import com.digisene.taskmanagement.dto.TodoRequestDTO;
import com.digisene.taskmanagement.dto.TodoResponseDTO;
import com.digisene.taskmanagement.service.ITodoService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final ITodoService todoService;

    public TodoController(ITodoService todoService){
        this.todoService = todoService;
    }

    @PostMapping
    public ResponseEntity<ApiResponse<TodoResponseDTO>> createTodo(@Valid @RequestBody TodoRequestDTO dto){
        TodoResponseDTO created = todoService.createTodo(dto);
        ApiResponse<TodoResponseDTO> response = new ApiResponse<>("Todo created", true, created);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<TodoResponseDTO>>> getAllTodo(){
        List<TodoResponseDTO> list = todoService.getAllTodos();

        ApiResponse<List<TodoResponseDTO>> response = new ApiResponse<>("All todos", true, list);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<TodoResponseDTO>> getTodoById(@PathVariable Long id){
        TodoResponseDTO dto = todoService.getTodoById(id);

        ApiResponse<TodoResponseDTO> response = new ApiResponse<>("Todo details", true, dto);
        return ResponseEntity.ok().body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<TodoResponseDTO>> updateTodo(@PathVariable Long id, @Valid @RequestBody TodoRequestDTO dto){
        TodoResponseDTO updatedTodo = todoService.updateTodo(id, dto);
        ApiResponse<TodoResponseDTO> response = new ApiResponse<>("Todo updated", true, updatedTodo);
        return ResponseEntity.ok().body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteTodo(@PathVariable Long id){
        todoService.deleteTodo(id);
        ApiResponse<Object> response = new ApiResponse<>("Todo deleted", true, null);
        return ResponseEntity.ok().body(response);
    }
}
