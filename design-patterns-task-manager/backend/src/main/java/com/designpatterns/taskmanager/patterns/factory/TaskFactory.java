package com.designpatterns.taskmanager.patterns.factory;

import com.designpatterns.taskmanager.model.Task;
import com.designpatterns.taskmanager.model.Task.TaskType;
import com.designpatterns.taskmanager.model.Task.Priority;
import java.time.LocalDateTime;

/**
 * FACTORY PATTERN
 * Creates different types of tasks with predefined configurations.
 * Encapsulates object creation logic.
 */
public class TaskFactory {

    /**
     * Factory method to create tasks based on type
     */
    public static Task createTask(TaskType type, String title, String description) {
        Task task = new Task(title, description, type, getDefaultPriority(type));

        // Configure task based on type
        switch (type) {
            case BUG:
                configureBugTask(task);
                break;
            case FEATURE:
                configureFeatureTask(task);
                break;
            case ENHANCEMENT:
                configureEnhancementTask(task);
                break;
            case DOCUMENTATION:
                configureDocumentationTask(task);
                break;
            case RESEARCH:
                configureResearchTask(task);
                break;
            default:
                throw new IllegalArgumentException("Unknown task type: " + type);
        }

        return task;
    }

    private static Priority getDefaultPriority(TaskType type) {
        return switch (type) {
            case BUG -> Priority.HIGH;
            case FEATURE -> Priority.MEDIUM;
            case ENHANCEMENT -> Priority.MEDIUM;
            case DOCUMENTATION -> Priority.LOW;
            case RESEARCH -> Priority.MEDIUM;
        };
    }

    private static void configureBugTask(Task task) {
        task.setEstimatedHours(4);
        task.setDueDate(LocalDateTime.now().plusDays(2)); // Bugs need quick fixes
        task.setTags("bug,urgent");
    }

    private static void configureFeatureTask(Task task) {
        task.setEstimatedHours(16);
        task.setDueDate(LocalDateTime.now().plusWeeks(2));
        task.setTags("feature,new");
    }

    private static void configureEnhancementTask(Task task) {
        task.setEstimatedHours(8);
        task.setDueDate(LocalDateTime.now().plusWeeks(1));
        task.setTags("enhancement,improvement");
    }

    private static void configureDocumentationTask(Task task) {
        task.setEstimatedHours(2);
        task.setDueDate(LocalDateTime.now().plusDays(5));
        task.setTags("documentation,writing");
    }

    private static void configureResearchTask(Task task) {
        task.setEstimatedHours(12);
        task.setDueDate(LocalDateTime.now().plusWeeks(1));
        task.setTags("research,analysis");
    }

    /**
     * Quick factory methods for common task types
     */
    public static Task createBugTask(String title, String description) {
        return createTask(TaskType.BUG, title, description);
    }

    public static Task createFeatureTask(String title, String description) {
        return createTask(TaskType.FEATURE, title, description);
    }

    public static Task createEnhancementTask(String title, String description) {
        return createTask(TaskType.ENHANCEMENT, title, description);
    }

    public static Task createDocumentationTask(String title, String description) {
        return createTask(TaskType.DOCUMENTATION, title, description);
    }

    public static Task createResearchTask(String title, String description) {
        return createTask(TaskType.RESEARCH, title, description);
    }
}
