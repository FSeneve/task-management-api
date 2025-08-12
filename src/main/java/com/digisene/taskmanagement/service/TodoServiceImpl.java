package com.digisene.taskmanagement.service;

import com.digisene.taskmanagement.dto.TodoRequestDTO;
import com.digisene.taskmanagement.dto.TodoResponseDTO;
import com.digisene.taskmanagement.entity.Todo;
import com.digisene.taskmanagement.exception.ResourceNotFoundException;
import com.digisene.taskmanagement.mapper.TodoMapper;
import com.digisene.taskmanagement.repository.TodoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class TodoServiceImpl implements ITodoService{

    private final TodoRepository todoRepository;

    public TodoServiceImpl(TodoRepository todoRepository){
        this.todoRepository = todoRepository;
    }

    @Override
    public TodoResponseDTO createTodo(TodoRequestDTO todoRequestDTO) {
        Todo entity = TodoMapper.toEntity(todoRequestDTO);
        Todo saved = todoRepository.save(entity);
        return TodoMapper.toDTO(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TodoResponseDTO> getAllTodos() {
        List<Todo> todos = todoRepository.findAll();
        return todos.stream().map(TodoMapper::toDTO).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public TodoResponseDTO getTodoById(Long id) {
        Todo todo = todoRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Todo not found"));
        return TodoMapper.toDTO(todo);
    }

    @Override
    public TodoResponseDTO updateTodo(Long id, TodoRequestDTO todoRequestDTO) {
        Todo entity = todoRepository.findById(id).orElseThrow(()-> new ResourceNotFoundException("Todo not found"));
        TodoMapper.updateEntityFromDto(todoRequestDTO, entity);
        Todo updated = todoRepository.save(entity);
        return TodoMapper.toDTO(updated);
    }

    @Override
    public void deleteTodo(Long id) {
        if(!todoRepository.existsById(id)) throw new ResourceNotFoundException("Todo not found with id " + id);

        todoRepository.deleteById(id);
    }
}
