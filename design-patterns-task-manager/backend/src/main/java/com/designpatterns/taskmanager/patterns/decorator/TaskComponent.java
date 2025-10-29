package com.designpatterns.taskmanager.patterns.decorator;

/**
 * DECORATOR PATTERN - Component Interface
 * Base interface for tasks that can be decorated
 */
public interface TaskComponent {
    String getDescription();
    double getCost();
    int getComplexityScore();
}
