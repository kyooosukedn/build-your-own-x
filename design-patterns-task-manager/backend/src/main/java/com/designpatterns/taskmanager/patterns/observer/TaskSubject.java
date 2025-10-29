package com.designpatterns.taskmanager.patterns.observer;

import com.designpatterns.taskmanager.model.Task;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

/**
 * OBSERVER PATTERN - Subject
 * Maintains list of observers and notifies them of task changes
 */
@Component
public class TaskSubject {

    private final List<TaskObserver> observers = new ArrayList<>();

    public void attach(TaskObserver observer) {
        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    public void detach(TaskObserver observer) {
        observers.remove(observer);
    }

    public void notifyTaskCreated(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskCreated(task);
        }
    }

    public void notifyTaskUpdated(Task task) {
        for (TaskObserver observer : observers) {
            observer.onTaskUpdated(task);
        }
    }

    public void notifyTaskDeleted(Long taskId) {
        for (TaskObserver observer : observers) {
            observer.onTaskDeleted(taskId);
        }
    }

    public void notifyTaskStatusChanged(Task task, Task.TaskStatus oldStatus, Task.TaskStatus newStatus) {
        for (TaskObserver observer : observers) {
            observer.onTaskStatusChanged(task, oldStatus, newStatus);
        }
    }

    public int getObserverCount() {
        return observers.size();
    }
}
