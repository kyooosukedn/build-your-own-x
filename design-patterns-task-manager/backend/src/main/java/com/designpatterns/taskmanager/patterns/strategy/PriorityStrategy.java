package com.designpatterns.taskmanager.patterns.strategy;

import com.designpatterns.taskmanager.model.Task;
import java.util.List;

/**
 * STRATEGY PATTERN - Strategy Interface
 * Defines the contract for different task prioritization algorithms
 */
public interface PriorityStrategy {
    List<Task> prioritize(List<Task> tasks);
    String getStrategyName();
}
