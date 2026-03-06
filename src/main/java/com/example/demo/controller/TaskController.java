package com.example.demo.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

import com.example.demo.Task;
import com.example.demo.TaskService;

@RestController
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    // 1. Get all tasks from the DB
    @GetMapping("/tasks")
    public List<Task> getTasks() {
        return taskService.getAllTasks();
    }

    // 2. Add a new task to the DB via URL (for testing easily)
    // Example: http://localhost:8080/add?desc=Learn-Spring
    @GetMapping("/add")
    public Task addTask(@RequestParam String desc) {
        return taskService.saveTask(desc);
    }
    
 // Example: http://localhost:8080/complete?id=1
    @GetMapping("/complete")
    public Task completeTask(@RequestParam Long id) {
        return taskService.completeTask(id);
    }
}