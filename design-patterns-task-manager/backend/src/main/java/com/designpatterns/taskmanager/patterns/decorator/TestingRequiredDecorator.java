package com.designpatterns.taskmanager.patterns.decorator;

/**
 * DECORATOR PATTERN - Concrete Decorator
 * Adds testing requirement to tasks
 */
public class TestingRequiredDecorator extends TaskDecorator {

    public TestingRequiredDecorator(TaskComponent task) {
        super(task);
    }

    @Override
    public String getDescription() {
        return wrappedTask.getDescription() + " [Testing Required]";
    }

    @Override
    public double getCost() {
        // Testing adds 25% to cost
        return wrappedTask.getCost() * 1.25;
    }

    @Override
    public int getComplexityScore() {
        // Testing adds to complexity
        return wrappedTask.getComplexityScore() + 4;
    }
}
