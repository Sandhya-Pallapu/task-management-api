package com.taskmangement.Project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.taskmangement.Project.payload.TaskDto;
import com.taskmangement.Project.service.TaskService;

@RestController
@RequestMapping("/api")
public class TaskController {

    @Autowired
    private TaskService taskService;

    @PostMapping("/{userid}/tasks")
    public ResponseEntity<TaskDto> saveTask(
            @PathVariable(name = "userid") Long userid,
            @RequestBody TaskDto taskDto) {
        return new ResponseEntity<>(taskService.saveTask(userid, taskDto), HttpStatus.CREATED);
    }

    @GetMapping("/{userid}/tasks")
    public ResponseEntity<List<TaskDto>> getAllTasks(
            @PathVariable(name = "userid") Long userid) {
        return new ResponseEntity<>(taskService.getAllTasks(userid), HttpStatus.OK);
    }

    @GetMapping("/{userid}/tasks/{taskid}")
    public ResponseEntity<TaskDto> getTask(
            @PathVariable(name = "userid") Long userid,
            @PathVariable(name = "taskid") Long taskid) {
        return new ResponseEntity<>(taskService.getTask(userid, taskid), HttpStatus.OK);
    }

    @DeleteMapping("/{userid}/tasks/{taskid}")
    public ResponseEntity<String> deleteTask(
            @PathVariable(name = "userid") Long userid,
            @PathVariable(name = "taskid") Long taskid) {
        taskService.deleteTask(userid, taskid);
        return new ResponseEntity<>("Task deleted successfully", HttpStatus.OK);
    }
}