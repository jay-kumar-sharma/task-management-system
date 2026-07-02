package com.assignment.service.impl;

import com.assignment.dto.TaskRequest;
import com.assignment.dto.TaskResponse;
import com.assignment.entity.Role;
import com.assignment.entity.Task;
import com.assignment.entity.User;
import com.assignment.exception.ResourceNotFoundException;
import com.assignment.repository.TaskRepository;
import com.assignment.repository.UserRepository;
import com.assignment.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskServiceImpl implements TaskService {

    private final TaskRepository taskRepository;

    private final UserRepository userRepository;


    private User getLoggedInUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));
    }


    private TaskResponse mapToResponse(Task task) {

        return TaskResponse.builder()
                .id(task.getId())
                .title(task.getTitle())
                .description(task.getDescription())
                .status(task.getStatus())
                .userId(task.getUser().getId())
                .username(task.getUser().getName())
                .build();
    }


    @Override
    public TaskResponse createTask(TaskRequest request) {

        User user = getLoggedInUser();

        Task task = Task.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .status(request.getStatus())
                .user(user)
                .build();

        return mapToResponse(taskRepository.save(task));

    }

    @Override
    public TaskResponse updateTask(Long id, TaskRequest request) {

        User loggedInUser = getLoggedInUser();

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found"));

        if (loggedInUser.getRole() != Role.ROLE_ADMIN &&
                !task.getUser().getId().equals(loggedInUser.getId())) {

            throw new RuntimeException("Access Denied");
        }

        task.setTitle(request.getTitle());
        task.setDescription(request.getDescription());
        task.setStatus(request.getStatus());

        return mapToResponse(taskRepository.save(task));
    }
    @Override
    public void deleteTask(Long id) {

        User loggedInUser = getLoggedInUser();

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found"));

        if (loggedInUser.getRole() != Role.ROLE_ADMIN &&
                !task.getUser().getId().equals(loggedInUser.getId())) {

            throw new RuntimeException("Access Denied");
        }

        taskRepository.delete(task);
    }

    @Override
    public TaskResponse getTaskById(Long id) {

        User loggedInUser = getLoggedInUser();

        Task task = taskRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Task not found"));

        if (loggedInUser.getRole() != Role.ROLE_ADMIN &&
                !task.getUser().getId().equals(loggedInUser.getId())) {

            throw new RuntimeException("Access Denied");
        }

        return mapToResponse(task);
    }

    @Override
    public List<TaskResponse> getAllTasks() {

        User loggedInUser = getLoggedInUser();

        List<Task> tasks;

        if (loggedInUser.getRole() == Role.ROLE_ADMIN) {

            tasks = taskRepository.findAll();

        } else {

            tasks = taskRepository.findByUser(loggedInUser);

        }

        return tasks.stream()
                .map(this::mapToResponse)
                .toList();
    }
}