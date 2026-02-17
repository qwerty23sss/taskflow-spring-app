package com.taskflow.app.service;

import com.taskflow.app.model.Task;
import com.taskflow.app.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {
    
    @Autowired
    private TaskRepository taskRepository;
    
    public List<Task> getAllTasks() {
        return taskRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public List<Task> getActiveTasks() {
        return taskRepository.findByCompleted(false);
    }
    
    public List<Task> getCompletedTasks() {
        return taskRepository.findByCompleted(true);
    }
    
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }
    
    public Task createTask(Task task) {
        task.setCreatedAt(LocalDateTime.now());
        task.setCompleted(false);
        return taskRepository.save(task);
    }
    
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача не найдена с id: " + id));
        
        task.setText(taskDetails.getText());
        task.setPriority(taskDetails.getPriority());
        
        return taskRepository.save(task);
    }
    
    public Task toggleTaskCompletion(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Задача не найдена с id: " + id));
        
        task.setCompleted(!task.getCompleted());
        task.setCompletedAt(task.getCompleted() ? LocalDateTime.now() : null);
        
        return taskRepository.save(task);
    }
    
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
    }
    
    public Long getTotalCount() {
        return taskRepository.count();
    }
    
    public Long getActiveCount() {
        return taskRepository.countByCompleted(false);
    }
    
    public Long getCompletedCount() {
        return taskRepository.countByCompleted(true);
    }
}
