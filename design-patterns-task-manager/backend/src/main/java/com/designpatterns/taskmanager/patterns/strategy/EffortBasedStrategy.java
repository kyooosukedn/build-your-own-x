package com.designpatterns.taskmanager.patterns.strategy;

import com.designpatterns.taskmanager.model.Task;
import org.springframework.stereotype.Component;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/**
 * STRATEGY PATTERN - Concrete Strategy
 * Prioritizes tasks based on estimated effort (quick wins first)
 */
@Component
public class EffortBasedStrategy implements PriorityStrategy {

    @Override
    public List<Task> prioritize(List<Task> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparingInt(Task::getEstimatedHours))
                .collect(Collectors.toList());
    }

    @Override
    public String getStrategyName() {
        return "Effort-Based (Quick Wins)";
    }
}
