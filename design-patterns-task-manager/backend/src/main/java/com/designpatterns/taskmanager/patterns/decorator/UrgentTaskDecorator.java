package com.designpatterns.taskmanager.patterns.decorator;

/**
 * DECORATOR PATTERN - Concrete Decorator
 * Adds urgency feature to tasks (increases cost and complexity)
 */
public class UrgentTaskDecorator extends TaskDecorator {

    public UrgentTaskDecorator(TaskComponent task) {
        super(task);
    }

    @Override
    public String getDescription() {
        return wrappedTask.getDescription() + " [URGENT]";
    }

    @Override
    public double getCost() {
        // Urgent tasks cost 50% more
        return wrappedTask.getCost() * 1.5;
    }

    @Override
    public int getComplexityScore() {
        // Urgency adds pressure, increases complexity
        return wrappedTask.getComplexityScore() + 3;
    }
}
