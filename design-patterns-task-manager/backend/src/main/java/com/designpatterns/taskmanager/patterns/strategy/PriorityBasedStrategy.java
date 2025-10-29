package com.designpatterns.taskmanager.patterns.strategy;

import com.designpatterns.taskmanager.model.Task;
import org.springframework.stereotype.Component;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * STRATEGY PATTERN - Concrete Strategy
 * Prioritizes tasks based on priority level (CRITICAL > HIGH > MEDIUM > LOW)
 */
@Component
public class PriorityBasedStrategy implements PriorityStrategy {

    private static final java.util.Map<Task.Priority, Integer> PRIORITY_WEIGHTS = java.util.Map.of(
            Task.Priority.CRITICAL, 4,
            Task.Priority.HIGH, 3,
            Task.Priority.MEDIUM, 2,
            Task.Priority.LOW, 1
    );

    @Override
    public List<Task> prioritize(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparingInt(task ->
                        -PRIORITY_WEIGHTS.getOrDefault(task.getPriority(), 0)))
                .collect(Collectors.toList());
    }

    @Override
    public String getStrategyName() {
        return "Priority-Based";
    }
}
