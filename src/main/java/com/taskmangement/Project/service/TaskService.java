package com.taskmangement.Project.service;

import java.util.List;

import com.taskmangement.Project.payload.TaskDto;

public interface TaskService {

    TaskDto saveTask(Long userId, TaskDto taskDto);

    List<TaskDto> getAllTasks(Long userId);

    TaskDto getTask(Long userId, Long taskId);

    void deleteTask(Long userId, Long taskId);
}