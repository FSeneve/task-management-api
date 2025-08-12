package com.digisene.taskmanagement.service;

import com.digisene.taskmanagement.dto.TodoRequestDTO;
import com.digisene.taskmanagement.dto.TodoResponseDTO;

import java.util.List;

public interface ITodoService {
    TodoResponseDTO createTodo(TodoRequestDTO todoRequestDTO);

    List<TodoResponseDTO> getAllTodos();

    TodoResponseDTO getTodoById(Long id);

    TodoResponseDTO updateTodo(Long id, TodoRequestDTO todoRequestDTO);

    void deleteTodo(Long id);
}
