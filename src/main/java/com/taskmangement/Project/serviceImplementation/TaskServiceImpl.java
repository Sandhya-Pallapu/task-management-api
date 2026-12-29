package com.taskmangement.Project.serviceImplementation;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.taskmangement.Project.entity.Task;
import com.taskmangement.Project.entity.Users;
import com.taskmangement.Project.exception.TaskNotFoundException;
import com.taskmangement.Project.exception.UserNotFound;
import com.taskmangement.Project.payload.TaskDto;
import com.taskmangement.Project.repository.TaskRepository;
import com.taskmangement.Project.repository.UserRepository;
import com.taskmangement.Project.service.TaskService;

@Service
public class TaskServiceImpl implements TaskService {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskRepository taskRepository;

    @Override
    public TaskDto saveTask(Long userId, TaskDto taskDto) {
        Users user = findUser(userId);

        Task task = modelMapper.map(taskDto, Task.class);
        task.setId(null);
        task.setUsers(user);
        Task savedTask = taskRepository.save(task);
        return modelMapper.map(savedTask, TaskDto.class);
    }

    @Override
    public List<TaskDto> getAllTasks(Long userId) {
        findUser(userId);

        return taskRepository.findAllByUsersId(userId)
                .stream()
                .map(task -> modelMapper.map(task, TaskDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public TaskDto getTask(Long userId, Long taskId) {
        findUser(userId);
        Task task = findTask(userId, taskId);
        return modelMapper.map(task, TaskDto.class);
    }

    @Override
    public void deleteTask(Long userId, Long taskId) {
        findUser(userId);
        Task task = findTask(userId, taskId);
        taskRepository.delete(task);
    }

    private Users findUser(Long userId) {
        Users user = userRepository.findById(userId)
                .orElseThrow(() -> new UserNotFound(
                        String.format("User Id %d not found", userId)));

        // only the logged-in user can use his own id
        String loggedInEmail = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        if (!user.getEmail().equals(loggedInEmail)) {
            throw new AccessDeniedException("You can access only your own tasks");
        }
        return user;
    }

    private Task findTask(Long userId, Long taskId) {
        return taskRepository.findByIdAndUsersId(taskId, userId)
                .orElseThrow(() -> new TaskNotFoundException(
                        String.format("Task Id %d not found", taskId)));
    }
}