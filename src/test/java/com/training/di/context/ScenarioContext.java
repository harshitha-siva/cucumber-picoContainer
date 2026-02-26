package com.training.di.context;

import java.util.HashMap;
import java.util.Map;

/**
 * ScenarioContext stores data that needs to be shared across step definition classes
 * within a single Cucumber scenario. Useful for Dependency Injection frameworks like PicoContainer.
 */
public class ScenarioContext {

    /** Stores scenario-level key-value pairs */
    private final Map<String, Object> data = new HashMap<>();

    /**
     * Save any value using a key.
     *
     * @param key   the lookup key
     * @param value the value to store
     */
    public void set(String key, Object value) {
        data.put(key, value);
    }

    /**
     * Retrieve a stored value.
     *
     * @param key the lookup key
     * @return the stored value (or null if not found)
     */
    public Object get(String key) {
        return data.get(key);
    }

    /**
     * Check if the given key exists in the context.
     *
     * @param key the key to check
     * @return true if present, false otherwise
     */
    public boolean contains(String key) {
        return data.containsKey(key);
    }

    /**
     * Clear all stored context values.
     * Useful when manually resetting scenario context.
     */
    public void clear() {
        data.clear();
    }
}