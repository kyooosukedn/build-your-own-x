package com.designpatterns.taskmanager.patterns.decorator;

/**
 * DECORATOR PATTERN - Concrete Decorator
 * Adds code review requirement to tasks
 */
public class CodeReviewDecorator extends TaskDecorator {

    public CodeReviewDecorator(TaskComponent task) {
        super(task);
    }

    @Override
    public String getDescription() {
        return wrappedTask.getDescription() + " [Requires Code Review]";
    }

    @Override
    public double getCost() {
        // Code review adds 2 hours
        return wrappedTask.getCost() + (2 * 50.0);
    }

    @Override
    public int getComplexityScore() {
        // Review adds complexity
        return wrappedTask.getComplexityScore() + 2;
    }
}
