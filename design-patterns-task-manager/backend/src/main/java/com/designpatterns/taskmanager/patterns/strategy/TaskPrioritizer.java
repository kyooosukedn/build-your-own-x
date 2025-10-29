package com.designpatterns.taskmanager.patterns.strategy;

import com.designpatterns.taskmanager.model.Task;
import org.springframework.stereotype.Component;
import java.util.List;

/**
 * STRATEGY PATTERN - Context
 * Uses different prioritization strategies at runtime
 */
@Component
public class TaskPrioritizer {

    private PriorityStrategy strategy;

    public TaskPrioritizer() {
        // Default strategy
        this.strategy = new PriorityBasedStrategy();
    }

    public void setStrategy(PriorityStrategy strategy) {
        this.strategy = strategy;
    }

    public List<Task> prioritizeTasks(List<Task> tasks) {
        return strategy.prioritize(tasks);
    }

    public String getCurrentStrategy() {
        return strategy.getStrategyName();
    }
}
