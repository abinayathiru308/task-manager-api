package com.task.management.mapper;

import com.task.management.dto.TaskRequestDTO;
import com.task.management.dto.TaskResponseDTO;
import com.task.management.model.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public Task toEntity(TaskRequestDTO dto) {
        return Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .dueDate(dto.getDueDate())
                .priority(dto.getPriority())
                .status(dto.getStatus())
                .build();
    }

    public TaskResponseDTO toResponse(Task task) {
        return TaskResponseDTO.builder()
                .taskId(task.getTaskId())
                .title(task.getTitle())
                .description(task.getDescription())
                .dueDate(task.getDueDate())
                .priority(task.getPriority())
                .status(task.getStatus())
                .build();
    }
}