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

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*")
public class TaskController {

    @Autowired
    private TaskService taskService;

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

    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskService.getAllTasks());
    }

    @GetMapping("/prioritized")
    public ResponseEntity<List<Task>> getPrioritizedTasks(
            @RequestParam(defaultValue = "PRIORITY") String strategy) {
        List<Task> tasks = taskService.getPrioritizedTasks(strategy);
        return ResponseEntity.ok(tasks);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskService.getTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @RequestBody Task task) {
        try {
            Task updatedTask = taskService.updateTask(id, task);
            return ResponseEntity.ok(updatedTask);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        taskService.deleteTask(id);
        return ResponseEntity.noContent().build();
    }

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

    @GetMapping("/notifications")
    public ResponseEntity<List<String>> getNotifications() {
        return ResponseEntity.ok(taskService.getNotifications());
    }

    @GetMapping("/config/{key}")
    public ResponseEntity<Map<String, String>> getConfiguration(@PathVariable String key) {
        String value = taskService.getConfiguration(key);
        Map<String, String> response = new HashMap<>();
        response.put("key", key);
        response.put("value", value);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String, String>> healthCheck() {
        Map<String, String> response = new HashMap<>();
        response.put("status", "UP");
        response.put("message", "Design Patterns Task Manager API is running");
        return ResponseEntity.ok(response);
    }
}
