package com.assignment.controller;

import com.assignment.dto.TaskRequest;
import com.assignment.dto.TaskResponse;
import com.assignment.exception.ApiResponse;
import com.assignment.service.TaskService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TaskResponse createTask(@Valid @RequestBody TaskRequest request){

        return taskService.createTask(request);
    }

    @GetMapping
    public List<TaskResponse> getAllTasks(){

        return taskService.getAllTasks();
    }

    @GetMapping("/{id}")
    public TaskResponse getTask(@PathVariable Long id){

        return taskService.getTaskById(id);
    }

    @PutMapping("/{id}")
    public TaskResponse updateTask(
            @PathVariable Long id,
            @Valid @RequestBody TaskRequest request){

        return taskService.updateTask(id, request);
    }

    @DeleteMapping("/{id}")
    public ApiResponse deleteTask(@PathVariable Long id){

        taskService.deleteTask(id);

        return new ApiResponse(true,"Task Deleted Successfully");
    }

}