package com.taskflow.app.repository;

import com.taskflow.app.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    
    List<Task> findByCompletedOrderByCreatedAtDesc(Boolean completed);
    
    List<Task> findByPriorityOrderByCreatedAtDesc(String priority);
    
    List<Task> findAllByOrderByCreatedAtDesc();
    
    List<Task> findByTextContainingIgnoreCaseOrderByCreatedAtDesc(String text);
    
    Long countByCompleted(Boolean completed);
    
    Long countByPriorityAndCompleted(String priority, Boolean completed);
}
