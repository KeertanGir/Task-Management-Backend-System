package com.taskmanager.taskmanagement.dtos;

import com.taskmanager.taskmanagement.enums.Priority;
import com.taskmanager.taskmanagement.enums.TaskStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TaskResponseDto {
    private Long id;

    private String title;

    private String description;

    private LocalDate dueDate;

    private TaskStatus status;

    private Priority priority;
}
