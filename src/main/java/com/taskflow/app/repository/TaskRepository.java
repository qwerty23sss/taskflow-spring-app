package com.taskflow.app.repository;

import com.taskflow.app.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    List<Task> findByCompleted(Boolean completed);
    
    List<Task> findByPriority(String priority);
    
    List<Task> findAllByOrderByCreatedAtDesc();
    
    Long countByCompleted(Boolean completed);
}
