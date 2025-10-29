package com.designpatterns.taskmanager.patterns.decorator;

/**
 * DECORATOR PATTERN - Concrete Decorator
 * Adds documentation requirement to tasks
 */
public class DocumentationDecorator extends TaskDecorator {

    public DocumentationDecorator(TaskComponent task) {
        super(task);
    }

    @Override
    public String getDescription() {
        return wrappedTask.getDescription() + " [Documentation Required]";
    }

    @Override
    public double getCost() {
        // Documentation adds 1.5 hours
        return wrappedTask.getCost() + (1.5 * 50.0);
    }

    @Override
    public int getComplexityScore() {
        // Documentation is relatively simple
        return wrappedTask.getComplexityScore() + 1;
    }
}
