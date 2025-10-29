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
        taskSubject.attach(loggingObserver);
        taskSubject.attach(notificationObserver);
        configManager = ConfigurationManager.getInstance();
    }

    public Task createTask(Task.TaskType type, String title, String description) {
        Task task = TaskFactory.createTask(type, title, description);
        task = taskRepository.save(task);
        taskSubject.notifyTaskCreated(task);
        return task;
    }

    public List<Task> getAllTasks() {
        return taskRepository.findAll();
    }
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

    public Optional<Task> getTaskById(Long id) {
        return taskRepository.findById(id);
    }

    public Task updateTask(Long id, Task updatedTask) {
        return taskRepository.findById(id).map(task -> {
            Task.TaskStatus oldStatus = task.getStatus();

            task.setTitle(updatedTask.getTitle());
            task.setDescription(updatedTask.getDescription());
            task.setStatus(updatedTask.getStatus());
            task.setPriority(updatedTask.getPriority());
            task.setAssignedTo(updatedTask.getAssignedTo());

            task = taskRepository.save(task);
            taskSubject.notifyTaskUpdated(task);

            if (!oldStatus.equals(task.getStatus())) {
                taskSubject.notifyTaskStatusChanged(task, oldStatus, task.getStatus());
            }

            return task;
        }).orElseThrow(() -> new RuntimeException("Task not found with id: " + id));
    }

    public void deleteTask(Long id) {
        taskRepository.deleteById(id);
        taskSubject.notifyTaskDeleted(id);
    }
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

    public String getConfiguration(String key) {
        return configManager.getConfiguration(key);
    }

    public List<String> getNotifications() {
        return notificationObserver.getRecentNotifications();
    }
}
