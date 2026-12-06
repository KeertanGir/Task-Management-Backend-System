package com.taskmanager.taskmanagement.dtos;

import com.taskmanager.taskmanagement.enums.Priority;
import com.taskmanager.taskmanagement.enums.TaskStatus;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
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

    @NotBlank
    @Size(max = 100, min = 3 , message = "Title Should be Graterthan 3 and lessthan 100")
    private String title;

    @NotBlank
    @Size(max = 1000, min = 3 , message = "Title Should be Graterthan 3 and lessthan 100")
    private String description;

    @FutureOrPresent(message = "Date should me the Future Or Present")
    private LocalDate dueDate;


    private TaskStatus status;

    private Priority priority;

}
