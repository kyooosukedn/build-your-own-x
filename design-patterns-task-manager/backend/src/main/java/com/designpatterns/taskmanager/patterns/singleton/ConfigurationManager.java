package com.designpatterns.taskmanager.patterns.singleton;

import java.util.HashMap;
import java.util.Map;

/**
 * SINGLETON PATTERN
 * Ensures only one instance of ConfigurationManager exists throughout the application.
 * Thread-safe implementation using Bill Pugh Singleton Design.
 */
public class ConfigurationManager {

    private final Map<String, String> configurations;

    // Private constructor prevents instantiation from other classes
    private ConfigurationManager() {
        this.configurations = new HashMap<>();
        loadDefaultConfigurations();
    }

    // Bill Pugh Singleton - thread-safe and lazy initialization
    private static class SingletonHelper {
        private static final ConfigurationManager INSTANCE = new ConfigurationManager();
    }

    public static ConfigurationManager getInstance() {
        return SingletonHelper.INSTANCE;
    }

    private void loadDefaultConfigurations() {
        configurations.put("app.name", "Design Patterns Task Manager");
        configurations.put("app.version", "1.0.0");
        configurations.put("max.tasks.per.user", "100");
        configurations.put("notification.enabled", "true");
        configurations.put("default.priority", "MEDIUM");
    }

    public String getConfiguration(String key) {
        return configurations.getOrDefault(key, "NOT_FOUND");
    }

    public void setConfiguration(String key, String value) {
        configurations.put(key, value);
    }

    public Map<String, String> getAllConfigurations() {
        return new HashMap<>(configurations);
    }

    // Prevent cloning
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton cannot be cloned");
    }
}
