package com.designpatterns.taskmanager.service;

import com.designpatterns.taskmanager.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * JPA Repository for Task entity
 */
@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByStatus(Task.TaskStatus status);
    List<Task> findByType(Task.TaskType type);
    List<Task> findByPriority(Task.Priority priority);
}
