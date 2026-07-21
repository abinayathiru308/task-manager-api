package com.task.management.service;

import com.task.management.dto.TaskRequestDTO;
import com.task.management.dto.TaskResponseDTO;
import com.task.management.exception.TaskNotFoundException;
import com.task.management.mapper.TaskMapper;
import com.task.management.model.Task;
import com.task.management.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;

    public Page<TaskResponseDTO> getAllTasks(Pageable pageable) {
        return taskRepository.findAll(pageable).map(taskMapper::toResponse);
    }

    public TaskResponseDTO getTaskById(Long taskId) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));
        return taskMapper.toResponse(task);
    }

    public TaskResponseDTO createTask(TaskRequestDTO requestDTO) {
        Task task = taskMapper.toEntity(requestDTO);
        Task saved = taskRepository.save(task);
        return taskMapper.toResponse(saved);
    }

    public TaskResponseDTO updateTask(Long taskId, TaskRequestDTO requestDTO) {
        Task existing = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));

        existing.setTitle(requestDTO.getTitle());
        existing.setDescription(requestDTO.getDescription());
        existing.setDueDate(requestDTO.getDueDate());
        existing.setPriority(requestDTO.getPriority());
        existing.setStatus(requestDTO.getStatus());

        Task updated = taskRepository.save(existing);
        return taskMapper.toResponse(updated);
    }

    public void deleteTask(Long taskId) {
        if (!taskRepository.existsById(taskId)) {
            throw new TaskNotFoundException(taskId);
        }
        taskRepository.deleteById(taskId);
    }
}