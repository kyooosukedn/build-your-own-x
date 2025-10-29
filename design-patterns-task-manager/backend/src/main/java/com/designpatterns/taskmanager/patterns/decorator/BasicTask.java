package com.designpatterns.taskmanager.patterns.decorator;

import com.designpatterns.taskmanager.model.Task;

/**
 * DECORATOR PATTERN - Concrete Component
 * Basic task without any decorations
 */
public class BasicTask implements TaskComponent {

    private final Task task;

    public BasicTask(Task task) {
        this.task = task;
    }

    @Override
    public String getDescription() {
        return task.getDescription();
    }

    @Override
    public double getCost() {
        // Base cost calculation: estimated hours * hourly rate
        return task.getEstimatedHours() * 50.0; // $50/hour base rate
    }

    @Override
    public int getComplexityScore() {
        // Base complexity based on estimated hours
        return task.getEstimatedHours();
    }

    public Task getTask() {
        return task;
    }
}
