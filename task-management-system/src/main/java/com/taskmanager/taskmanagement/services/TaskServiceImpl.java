package com.taskmanager.taskmanagement.services;

import com.taskmanager.taskmanagement.dtos.TaskRequestDto;
import com.taskmanager.taskmanagement.dtos.TaskResponseDto;
import com.taskmanager.taskmanagement.entities.Task;
import com.taskmanager.taskmanagement.enums.Priority;
import com.taskmanager.taskmanagement.enums.TaskStatus;
import com.taskmanager.taskmanagement.exceptions.TaskNotFoundException;
import com.taskmanager.taskmanagement.repositories.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService{

    private final TaskRepository taskRepository;


    @Override
    public TaskResponseDto createTask(TaskRequestDto taskRequestDto) {

        Task task = Task.builder()
                .title(taskRequestDto.getTitle())
                .description(taskRequestDto.getDescription())
                .dueDate(taskRequestDto.getDueDate())
                .status(taskRequestDto.getStatus() != null ?
                        taskRequestDto.getStatus() : TaskStatus.PENDING)
                .priority(taskRequestDto.getPriority() != null ?
                         taskRequestDto.getPriority() : Priority.MEDIUM  )
                .build();

        Task saved = taskRepository.save(task);
        return mapToResponse(saved);
    }

    @Override
    public List<TaskResponseDto> getAllTasks() {
        return taskRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public TaskResponseDto updateTask(Long id, TaskRequestDto taskRequestDto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(()
                        -> new TaskNotFoundException("Task not found with ID: " + id) );

        task.setTitle(taskRequestDto.getTitle());
        task.setDescription(taskRequestDto.getDescription());
        task.setDueDate(taskRequestDto.getDueDate());

        if(taskRequestDto.getStatus() != null){
            task.setStatus(taskRequestDto.getStatus());
        }

        if(taskRequestDto.getPriority() != null ){
            task.setPriority(taskRequestDto.getPriority());
        }

        Task updated = taskRepository.save(task);
        return mapToResponse(updated);
    }

    @Override
    public TaskResponseDto getTaskById(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(()
                        -> new TaskNotFoundException("Task not found with ID: " + id) );

        return mapToResponse(task);
    }


    @Override
    public void deleteTask(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(()
                        -> new TaskNotFoundException("Task not found with ID: " + id) );

        taskRepository.deleteById(id);

    }

    TaskResponseDto mapToResponse(Task task){
       return new TaskResponseDto(
               task.getId(),
               task.getTitle(),
               task.getDescription(),
               task.getDueDate(),
               task.getStatus(),
               task.getPriority()
       );
    }
}
