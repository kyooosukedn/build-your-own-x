package com.designpatterns.taskmanager.patterns.observer;

import com.designpatterns.taskmanager.model.Task;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

/**
 * OBSERVER PATTERN - Concrete Observer
 * Sends notifications about task changes
 */
@Component
public class NotificationObserver implements TaskObserver {

    private final List<String> notifications = new ArrayList<>();

    @Override
    public void onTaskCreated(Task task) {
        String notification = String.format("New %s task created: '%s' with %s priority",
                task.getType(), task.getTitle(), task.getPriority());
        sendNotification(notification);
    }

    @Override
    public void onTaskUpdated(Task task) {
        String notification = String.format("Task '%s' has been updated", task.getTitle());
        sendNotification(notification);
    }

    @Override
    public void onTaskDeleted(Long taskId) {
        String notification = String.format("Task #%d has been deleted", taskId);
        sendNotification(notification);
    }

    @Override
    public void onTaskStatusChanged(Task task, Task.TaskStatus oldStatus, Task.TaskStatus newStatus) {
        String notification = String.format("Task '%s' moved from %s to %s",
                task.getTitle(), oldStatus, newStatus);
        sendNotification(notification);

        // Special notification for completed tasks
        if (newStatus == Task.TaskStatus.DONE) {
            sendNotification(String.format("🎉 Congratulations! Task '%s' is complete!", task.getTitle()));
        }
    }

    private void sendNotification(String message) {
        notifications.add(message);
        System.out.println("[Notification] " + message);
    }

    public List<String> getRecentNotifications() {
        return new ArrayList<>(notifications);
    }

    public void clearNotifications() {
        notifications.clear();
    }
}
