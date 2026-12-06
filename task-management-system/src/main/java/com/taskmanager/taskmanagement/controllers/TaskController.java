package com.taskmanager.taskmanagement.controllers;

import com.taskmanager.taskmanagement.dtos.TaskRequestDto;
import com.taskmanager.taskmanagement.dtos.TaskResponseDto;
import com.taskmanager.taskmanagement.services.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/task-management/api/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    public ResponseEntity<TaskResponseDto> createTask(@Valid @RequestBody TaskRequestDto taskRequestDto){
        URI location = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}").build().toUri();
        taskService.createTask(taskRequestDto);
        return ResponseEntity.created(location).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<TaskResponseDto>  updateTask(@PathVariable Long id,@Valid @RequestBody TaskRequestDto taskRequestDto){
        return ResponseEntity.ok(taskService.updateTask(id, taskRequestDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TaskResponseDto> getTaskById(@PathVariable Long id){
        return ResponseEntity.ok(taskService.getTaskById(id));
    }

    @GetMapping
    public ResponseEntity<List<TaskResponseDto>> getAllTasks(){
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id){
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
}
