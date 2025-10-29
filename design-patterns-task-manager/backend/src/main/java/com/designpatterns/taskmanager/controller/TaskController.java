package com.designpatterns.taskmanager.controller;

import com.designpatterns.taskmanager.model.Task;
import com.designpatterns.taskmanager.patterns.decorator.TaskComponent;
import com.designpatterns.taskmanager.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * REST API Controller for Task Management
 * Exposes all functionality including design pattern demonstrations
 */
@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskService taskService;

    /**
     * Create a new task using Factory Pattern
     * POST /api/tasks
     */
    @PostMapping
    public ResponseEntity<Task> createTask(@RequestBody Map<String, String> request) {
        try {
            Task.TaskType type = Task.TaskType.valueOf(request.get("type").toUpperCase());
            String title = request.get("title");
            String description = request.get("description");

            Task task = taskService.createTask(type, title, description);
            return ResponseEntity.status(HttpStatus.CREATED).body(task);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    /**
     * Get all tasks
     * GET /api/tasks
     */
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    /**
     * Get prioritized tasks using Strategy Pattern
     * GET /api/tasks/prioritized?strategy=PRIORITY|DEADLINE|EFFORT
     */
    @GetMapping("/prioritized")
    public ResponseEntity<List<Task>> getPrioritizedTasks(
            @RequestParam(defaultValue = "PRIORITY") String strategy) {
        List<Task> tasks = taskService.getPrioritizedTasks(strategy);
        return ResponseEntity.ok(tasks);
    }

    /**
     * Get task by ID
     * GET /api/tasks/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Update task
     * PUT /api/tasks/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task) {
        try {
            Task updatedTask = taskService.updateTask(id, task);
            return ResponseEntity.ok(updatedTask);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Delete task
     * DELETE /api/tasks/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Decorate a task with additional features using Decorator Pattern
     * POST /api/tasks/{id}/decorate
     * Body: { "decorators": ["URGENT", "CODE_REVIEW", "TESTING", "DOCUMENTATION"] }
     */
    @PostMapping("/{id}/decorate")
    public ResponseEntity<Map<String, Object>> decorateTask(
            @PathVariable Long id,
            @RequestBody Map<String, List<String>> request) {
        try {
            List<String> decorators = request.get("decorators");
            TaskComponent decorated = taskService.decorateTask(id, decorators);

            Map<String, Object> response = new HashMap<>();
            response.put("description", decorated.getDescription());
            response.put("cost", decorated.getCost());
            response.put("complexityScore", decorated.getComplexityScore());
            response.put("appliedDecorators", decorators);

            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get notifications (Observer Pattern)
     * GET /api/notifications
     */
    @GetMapping("/notifications")
    public ResponseEntity<List<String>> getNotifications() {
        return ResponseEntity.ok(taskService.getNotifications());
    }

    /**
     * Get configuration (Singleton Pattern)
     * GET /api/config/{key}
     */
    @GetMapping("/config/{key}")
    public ResponseEntity<Map<String, String>> getConfiguration(@PathVariable String key) {
        String value = taskService.getConfiguration(key);
        Map<String, String> response = new HashMap<>();
        response.put("key", key);
        response.put("value", value);
        return ResponseEntity.ok(response);
    }

    /**
     * Health check endpoint
     * GET /api/tasks/health
     */
    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Design Patterns Task Manager API is running");
        return ResponseEntity.ok(response);
    }
}
