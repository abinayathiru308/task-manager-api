package com.task.management.service;

import com.task.management.dto.TaskRequestDTO;
import com.task.management.dto.TaskResponseDTO;
import com.task.management.enums.Priority;
import com.task.management.enums.Status;
import com.task.management.exception.TaskNotFoundException;
import com.task.management.mapper.TaskMapper;
import com.task.management.model.Task;
import com.task.management.repository.TaskRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TaskServiceTest {

    @InjectMocks
    private TaskService taskService;

    @Mock
    private TaskRepository taskRepository;
    @Mock
    private TaskMapper taskMapper;

    private Task task1;
    private TaskResponseDTO responseDto1;

    private Task task2;
    private TaskResponseDTO responseDto2;

    @BeforeEach
    public void init() {
        task1 = new Task(1L, "Write report", "Quarterly report",
                LocalDate.now().plusDays(5), Priority.HIGH, Status.PENDING);
        responseDto1 = new TaskResponseDTO(1L, "Write report", "Quarterly report",
                LocalDate.now().plusDays(5), Priority.HIGH, Status.PENDING);

        task2 = new Task(2L, "Fix bug", "Login page issue",
                LocalDate.now().plusDays(2), Priority.MEDIUM, Status.IN_PROGRESS);
        responseDto2 = new TaskResponseDTO(2L, "Fix bug", "Login page issue",
                LocalDate.now().plusDays(2), Priority.MEDIUM, Status.IN_PROGRESS);
    }

    @Test
    public void getByIdTestPresent() {
        when(taskRepository.findById(1L)).thenReturn(Optional.of(task1));
        when(taskMapper.toResponse(task1)).thenReturn(responseDto1);

        Assertions.assertEquals(responseDto1, taskService.getTaskById(1L));

        verify(taskRepository, times(1)).findById(1L);
    }

    @Test
    public void getByIdTestNotPresent() {
        when(taskRepository.findById(99L)).thenReturn(Optional.empty());

        Assertions.assertEquals("Task not found with id: 99",
                Assertions.assertThrows(TaskNotFoundException.class, () -> {
                    taskService.getTaskById(99L);
                }).getMessage());
    }

    @Test
    public void getAllTest() {
        int page = 0;
        int size = 2;
        Pageable pageable = PageRequest.of(page, size);

        Page<Task> taskPage = new PageImpl<>(List.of(task1, task2));
        when(taskRepository.findAll(pageable)).thenReturn(taskPage);
        when(taskMapper.toResponse(task1)).thenReturn(responseDto1);
        when(taskMapper.toResponse(task2)).thenReturn(responseDto2);

        Assertions.assertEquals(2, taskService.getAllTasks(pageable).getContent().size());

        verify(taskRepository, times(1)).findAll(pageable);
    }

    @Test
    public void createTest() {
        when(taskMapper.toEntity(any(TaskRequestDTO.class))).thenReturn(task1);
        when(taskRepository.save(any(Task.class))).thenReturn(task1);
        when(taskMapper.toResponse(task1)).thenReturn(responseDto1);

        TaskRequestDTO requestDto = new TaskRequestDTO(
                "Write report", "Quarterly report",
                LocalDate.now().plusDays(5), Priority.HIGH, Status.PENDING
        );

        taskService.createTask(requestDto);

        ArgumentCaptor<Task> taskCaptor = ArgumentCaptor.forClass(Task.class);
        verify(taskRepository, times(1)).save(taskCaptor.capture());

        Assertions.assertEquals(task1.getTitle(), taskCaptor.getValue().getTitle());
        Assertions.assertEquals(task1.getPriority(), taskCaptor.getValue().getPriority());
    }
}