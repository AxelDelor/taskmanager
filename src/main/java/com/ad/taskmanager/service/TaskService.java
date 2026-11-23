package com.ad.taskmanager.service;

import com.ad.taskmanager.dto.StatusRequest;
import com.ad.taskmanager.dto.TaskRequest;
import com.ad.taskmanager.dto.TaskResponse;
import com.ad.taskmanager.exception.TaskNotFoundException;
import com.ad.taskmanager.model.Task;
import com.ad.taskmanager.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TaskService {

    private final TaskRepository taskRepository;

    @Transactional(readOnly = true)
    public List<TaskResponse> getTasks() {
        return taskRepository.findAll(Sort.by(Sort.Direction.DESC, "id"))
                .stream()
                .map(this::taskToResponse)
                .toList();
    }

    @Transactional
    public TaskResponse addTask(TaskRequest taskRequest) {
        Task task = requestToTask(taskRequest);
        return taskToResponse(taskRepository.save(task));
    }

    @Transactional
    public TaskResponse updateStatus(Long taskId, StatusRequest request) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new TaskNotFoundException(taskId));
        task.setStatus(request.status());
        return taskToResponse(task);
    }

    // Private

    private TaskResponse taskToResponse(Task task) {
        return new TaskResponse(task.getId(), task.getTitle(), task.getDescription(), task.getStatus(), task.getCreationDate());
    }

    private Task requestToTask(TaskRequest taskRequest) {
        return Task.builder().title(taskRequest.title()).description(taskRequest.description()).build();
    }

}
