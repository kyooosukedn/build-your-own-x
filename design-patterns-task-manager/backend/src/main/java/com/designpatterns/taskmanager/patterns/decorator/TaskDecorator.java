package com.designpatterns.taskmanager.patterns.decorator;

 * Base class for all task decorators
public abstract class TaskDecorator implements TaskComponent {

    protected TaskComponent wrappedTask;

    public TaskDecorator(TaskComponent task) {
        this.wrappedTask = task;
    }

    @Override
    public String getDescription() {
        return wrappedTask.getDescription();
    }

    @Override
    public double getCost() {
        return wrappedTask.getCost();
    }

    @Override
    public int getComplexityScore() {
        return wrappedTask.getComplexityScore();
    }
}
