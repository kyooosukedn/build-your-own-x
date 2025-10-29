package com.designpatterns.taskmanager.patterns.decorator;

 * Base interface for tasks that can be decorated
public interface TaskComponent {
    String getDescription();
    double getCost();
    int getComplexityScore();
}
