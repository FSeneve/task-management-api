package com.digisene.taskmanagement.mapper;

import com.digisene.taskmanagement.dto.TodoRequestDTO;
import com.digisene.taskmanagement.dto.TodoResponseDTO;
import com.digisene.taskmanagement.entity.Todo;

public class TodoMapper {

    public static TodoResponseDTO toDTO(Todo todo){
        if(todo == null) return null;

        TodoResponseDTO todoResponseDTO = new TodoResponseDTO();

        todoResponseDTO.setId(todo.getId());
        todoResponseDTO.setTitle(todo.getTitle());
        todoResponseDTO.setDescription(todo.getDescription());
        todoResponseDTO.setCompleted(todo.isCompleted());

        return todoResponseDTO;
    }

    public static Todo toEntity(TodoRequestDTO todoRequestDTO){
        if(todoRequestDTO == null) return null;

        Todo todo = new Todo();

        todo.setTitle(todoRequestDTO.getTitle());
        todo.setDescription(todoRequestDTO.getDescription());

        if(todoRequestDTO.isCompleted()){
            todo.setCompleted(todo.isCompleted());
        }

        return todo;
    }

    public static void updateEntityFromDto(TodoRequestDTO todoRequestDTO, Todo entity){
        if(todoRequestDTO.getTitle() != null) entity.setTitle(todoRequestDTO.getTitle());
        if(todoRequestDTO.getDescription() != null) entity.setDescription(todoRequestDTO.getDescription());
        if(todoRequestDTO.isCompleted()) entity.setCompleted(todoRequestDTO.isCompleted());
    }
}
