package com.taskmanager.taskmanagement.dtos;

import com.taskmanager.taskmanagement.enums.Priority;
import com.taskmanager.taskmanagement.enums.TaskStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TaskRequestDto {

    private String title;

    private String description;

    private LocalDate dueDate;

    private TaskStatus status;

    private Priority priority;

}
