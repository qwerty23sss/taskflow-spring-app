package com.taskflow.app.controller;

import com.taskflow.app.exception.TaskNotFoundException;
import com.taskflow.app.model.Task;
import com.taskflow.app.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {
    
    private final TaskService taskService;
    
    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }
    
    @GetMapping
    public List<Task> getAllTasks(@RequestParam(required = false) String filter,
                                  @RequestParam(required = false) String priority,
                                  @RequestParam(required = false) String q) {
        return taskService.findTasks(filter, priority, q);
    }
    
    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new LinkedHashMap<>();
        stats.put("total", taskService.getTotalCount());
        stats.put("active", taskService.getActiveCount());
        stats.put("completed", taskService.getCompletedCount());
        stats.put("activeHigh", taskService.getActiveCountByPriority("high"));
        stats.put("activeMedium", taskService.getActiveCountByPriority("medium"));
        stats.put("activeLow", taskService.getActiveCountByPriority("low"));
        return stats;
    }
    
    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
    }
    
    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody Task task) {
        Task createdTask = taskService.createTask(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdTask);
    }
    
    @PutMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @Valid @RequestBody Task task) {
        return taskService.updateTask(id, task);
    }
    
    @PatchMapping("/{id}/toggle")
    public Task toggleTask(@PathVariable Long id) {
        return taskService.toggleTaskCompletion(id);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }
    
    @DeleteMapping("/completed")
    public Map<String, Integer> deleteCompletedTasks() {
        return Map.of("deleted", taskService.deleteCompletedTasks());
    }
}
