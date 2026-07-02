package com.assignment.service;

import com.assignment.dto.TaskRequest;
import com.assignment.dto.TaskResponse;

import java.util.List;

public interface TaskService {

    TaskResponse createTask(TaskRequest request);

    TaskResponse updateTask(Long id, TaskRequest request);

    void deleteTask(Long id);

    TaskResponse getTaskById(Long id);

    List<TaskResponse> getAllTasks();

}