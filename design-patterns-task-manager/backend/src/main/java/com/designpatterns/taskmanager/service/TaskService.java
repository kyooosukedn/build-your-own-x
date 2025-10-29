package com.designpatterns.taskmanager.service;

import com.designpatterns.taskmanager.model.Task;
import com.designpatterns.taskmanager.patterns.factory.TaskFactory;
import com.designpatterns.taskmanager.patterns.observer.TaskSubject;
import com.designpatterns.taskmanager.patterns.observer.LoggingObserver;
import com.designpatterns.taskmanager.patterns.observer.NotificationObserver;
import com.designpatterns.taskmanager.patterns.strategy.*;
import com.designpatterns.taskmanager.patterns.decorator.*;
import com.designpatterns.taskmanager.patterns.singleton.ConfigurationManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;

import java.util.List;
import java.util.Optional;

/**
 * Service layer demonstrating all design patterns in action
 */
@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private TaskSubject taskSubject;

    @Autowired
    private LoggingObserver loggingObserver;

    @Autowired
    private NotificationObserver notificationObserver;

    @Autowired
    private TaskPrioritizer taskPrioritizer;

    private ConfigurationManager configManager;

    @PostConstruct
    public void init() {
        // Register observers
        taskSubject.attach(loggingObserver);
        taskSubject.attach(notificationObserver);

        // Get singleton configuration manager
        configManager = ConfigurationManager.getInstance();
    }

    /**
     * Create a task using FACTORY PATTERN
     */
    public Task createTask(Task.TaskType type, String title, String description) {
        Task task = TaskFactory.createTask(type, title, description);
        task = taskRepository.save(task);

        // Notify observers (OBSERVER PATTERN)
        taskSubject.notifyTaskCreated(task);

        return task;
    }

    /**
     * Get all tasks
     */
    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }

    /**
     * Get prioritized tasks using STRATEGY PATTERN
     */
    public List<Task> getPrioritizedTasks(String strategyType) {
        List<Task> tasks = taskRepository.findAll();

        switch (strategyType.toUpperCase()) {
            case "PRIORITY":
                taskPrioritizer.setStrategy(new PriorityBasedStrategy());
                break;
            case "DEADLINE":
                taskPrioritizer.setStrategy(new DeadlineBasedStrategy());
                break;
            case "EFFORT":
                taskPrioritizer.setStrategy(new EffortBasedStrategy());
                break;
            default:
                taskPrioritizer.setStrategy(new PriorityBasedStrategy());
        }

        return taskPrioritizer.prioritizeTasks(tasks);
    }

    /**
     * Get task by ID
     */
    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    /**
     * Update task
     */
    public Task updateTask(Long id, Task updatedTask) {
        return taskRepository.findById(id).map(task -> {
            Task.TaskStatus oldStatus = task.getStatus();

            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setStatus(updatedTask.getStatus());
            task.setPriority(updatedTask.getPriority());
            task.setAssignedTo(updatedTask.getAssignedTo());

            task = taskRepository.save(task);

            // Notify observers
            taskSubject.notifyTaskUpdated(task);

            if (!oldStatus.equals(task.getStatus())) {
                taskSubject.notifyTaskStatusChanged(task, oldStatus, task.getStatus());
            }

            return task;
        }).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    /**
     * Delete task
     */
    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
        taskSubject.notifyTaskDeleted(id);
    }

    /**
     * Decorate task with additional features using DECORATOR PATTERN
     */
    public TaskComponent decorateTask(Long taskId, List<String> decorators) {
        Task task = taskRepository.findById(taskId)
                .orElseThrow(() -> new RuntimeException("Task not found"));

        TaskComponent decorated = new BasicTask(task);

        for (String decorator : decorators) {
            switch (decorator.toUpperCase()) {
                case "URGENT":
                    decorated = new UrgentTaskDecorator(decorated);
                    break;
                case "CODE_REVIEW":
                    decorated = new CodeReviewDecorator(decorated);
                    break;
                case "TESTING":
                    decorated = new TestingRequiredDecorator(decorated);
                    break;
                case "DOCUMENTATION":
                    decorated = new DocumentationDecorator(decorated);
                    break;
            }
        }

        return decorated;
    }

    /**
     * Get configuration using SINGLETON PATTERN
     */
    public String getConfiguration(String key) {
        return configManager.getConfiguration(key);
    }

    /**
     * Get recent notifications
     */
    public List<String> getNotifications() {
        return notificationObserver.getRecentNotifications();
    }
}
