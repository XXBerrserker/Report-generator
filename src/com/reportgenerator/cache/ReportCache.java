package com.reportgenerator.cache;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class ReportCache {

    private final Map<String, String> store = new HashMap<>();

    public void put(String key, String value) {
        store.put(key, value);
    }

    public Optional<String> get(String key) {
        return Optional.ofNullable(store.get(key));
    }

    public void invalidate(String key) {
        store.remove(key);
    }

    public void clear() {
        store.clear();
    }

    public boolean contains(String key) {
        return store.containsKey(key);
    }
}
