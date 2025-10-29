package com.designpatterns.taskmanager.patterns.strategy;

import com.designpatterns.taskmanager.model.Task;
import org.springframework.stereotype.Component;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * STRATEGY PATTERN - Concrete Strategy
 * Prioritizes tasks based on due date (earliest deadline first)
 */
@Component
public class DeadlineBasedStrategy implements PriorityStrategy {

    @Override
    public List<Task> prioritize(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparing(task ->
                    task.getDueDate() != null ? task.getDueDate() : java.time.LocalDateTime.MAX))
                .collect(Collectors.toList());
    }

    @Override
    public String getStrategyName() {
        return "Deadline-Based";
    }
}
