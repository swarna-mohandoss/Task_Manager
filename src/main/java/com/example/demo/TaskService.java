package com.example.demo;

import java.util.*;
import org.springframework.stereotype.Service;

@Service
public class TaskService {

    private final TaskRepository taskRepository;

    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // Method to get all tasks from DB
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    // Method to save a new task
    public Task saveTask(String description) {
        Task newTask = new Task();
        newTask.setDescription(description);
        newTask.setCompleted(false);
        return taskRepository.save(newTask);
    }
    
    public Task completeTask(Long id) {
        // Find the task by ID
        Task task = taskRepository.findById(id).orElseThrow();
        // Set it to true
        task.setCompleted(true);
        // Save the changes back to the DB
        return taskRepository.save(task);
    }
}