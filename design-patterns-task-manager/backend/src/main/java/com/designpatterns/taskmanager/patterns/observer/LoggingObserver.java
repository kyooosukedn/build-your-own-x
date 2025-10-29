package com.designpatterns.taskmanager.patterns.observer;

import com.designpatterns.taskmanager.model.Task;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * OBSERVER PATTERN - Concrete Observer
 * Logs all task-related events
 */
@Component
public class LoggingObserver implements TaskObserver {

    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    @Override
    public void onTaskCreated(Task task) {
        log(String.format("CREATED: Task #%d '%s' (Type: %s, Priority: %s)",
                task.getId(), task.getTitle(), task.getType(), task.getPriority()));
    }

    @Override
    public void onTaskUpdated(Task task) {
        log(String.format("UPDATED: Task #%d '%s' - Status: %s",
                task.getId(), task.getTitle(), task.getStatus()));
    }

    @Override
    public void onTaskDeleted(Long taskId) {
        log(String.format("DELETED: Task #%d", taskId));
    }

    @Override
    public void onTaskStatusChanged(Task task, Task.TaskStatus oldStatus, Task.TaskStatus newStatus) {
        log(String.format("STATUS_CHANGE: Task #%d '%s' - %s → %s",
                task.getId(), task.getTitle(), oldStatus, newStatus));
    }

    private void log(String message) {
        String timestamp = LocalDateTime.now().format(formatter);
        System.out.println(String.format("[%s] [TaskLogger] %s", timestamp, message));
    }
}
