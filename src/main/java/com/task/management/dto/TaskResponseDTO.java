package com.task.management.dto;

import com.task.management.enums.Priority;
import com.task.management.enums.Status;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TaskResponseDTO {
    private Long taskId;
    private String title;
    private String description;
    private LocalDate dueDate;
    private Priority priority;
    private Status status;
}