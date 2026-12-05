package com.taskmanager.taskmanagement.services;

import com.taskmanager.taskmanagement.dtos.TaskRequestDto;
import com.taskmanager.taskmanagement.dtos.TaskResponseDto;

import java.util.List;

public interface TaskService {

    TaskResponseDto createTask(TaskRequestDto taskRequestDto);

    List<TaskResponseDto> getAllTasks();

    TaskResponseDto updateTask(Long id ,TaskRequestDto taskRequestDto);

    TaskResponseDto getTaskById(Long id);

    void deleteTask(Long id);


}
