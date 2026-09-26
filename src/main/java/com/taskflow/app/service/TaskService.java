package com.taskflow.app.service;

import com.taskflow.app.exception.TaskNotFoundException;
import com.taskflow.app.model.Task;
import com.taskflow.app.repository.TaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class TaskService {
    
    private final TaskRepository taskRepository;
    
    public TaskService(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }
    
    public List<Task> getAllTasks() {
        return taskRepository.findAllByOrderByCreatedAtDesc();
    }
    
    public List<Task> getActiveTasks() {
        return taskRepository.findByCompletedOrderByCreatedAtDesc(false);
    }
    
    public List<Task> getCompletedTasks() {
        return taskRepository.findByCompletedOrderByCreatedAtDesc(true);
    }
    
    /**
     * Поиск задач с комбинацией фильтров. Любой параметр может быть null — тогда он не применяется.
     *
     * @param status   all / active / completed
     * @param priority low / medium / high
     * @param query    подстрока текста задачи (без учёта регистра)
     */
    public List<Task> findTasks(String status, String priority, String query) {
        String normalizedQuery = query == null ? "" : query.trim().toLowerCase(Locale.ROOT);
        return taskRepository.findAllByOrderByCreatedAtDesc().stream()
                .filter(task -> !"active".equals(status) || !task.getCompleted())
                .filter(task -> !"completed".equals(status) || task.getCompleted())
                .filter(task -> priority == null || priority.isBlank() || priority.equals(task.getPriority()))
                .filter(task -> normalizedQuery.isEmpty()
                        || task.getText().toLowerCase(Locale.ROOT).contains(normalizedQuery))
                .toList();
    }
    
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }
    
    public Task createTask(Task task) {
        task.setId(null);
        task.setText(task.getText().trim());
        task.setCreatedAt(LocalDateTime.now());
        task.setCompleted(false);
        task.setCompletedAt(null);
        if (task.getPriority() == null) {
            task.setPriority("medium");
        }
        return taskRepository.save(task);
    }
    
    public Task updateTask(Long id, Task taskDetails) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        
        task.setText(taskDetails.getText().trim());
        if (taskDetails.getPriority() != null) {
            task.setPriority(taskDetails.getPriority());
        }
        
        return taskRepository.save(task);
    }
    
    public Task toggleTaskCompletion(Long id) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFoundException(id));
        
        task.setCompleted(!task.getCompleted());
        task.setCompletedAt(task.getCompleted() ? LocalDateTime.now() : null);
        
        return taskRepository.save(task);
    }
    
    public void deleteTask(Long id) {
        if (!taskRepository.existsById(id)) {
            throw new TaskNotFoundException(id);
        }
        taskRepository.deleteById(id);
    }
    
    @Transactional
    public int deleteCompletedTasks() {
        List<Task> completed = taskRepository.findByCompletedOrderByCreatedAtDesc(true);
        taskRepository.deleteAll(completed);
        return completed.size();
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
    
    public Long getActiveCountByPriority(String priority) {
        return taskRepository.countByPriorityAndCompleted(priority, false);
    }
}
