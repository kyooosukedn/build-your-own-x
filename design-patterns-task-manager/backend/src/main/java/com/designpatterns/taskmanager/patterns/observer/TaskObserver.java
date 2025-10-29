package com.designpatterns.taskmanager.patterns.observer;

import com.designpatterns.taskmanager.model.Task;

/**
 * OBSERVER PATTERN - Observer Interface
 * Defines the contract for objects that want to be notified of task changes
 */
public interface TaskObserver {
    void onTaskCreated(Task task);
    void onTaskUpdated(Task task);
    void onTaskDeleted(Long taskId);
    void onTaskStatusChanged(Task task, Task.TaskStatus oldStatus, Task.TaskStatus newStatus);
}
