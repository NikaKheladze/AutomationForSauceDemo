package com.saucedemo.utils;

import java.util.HashMap;
import java.util.Map;

public class ScenarioContext {

    private final Map<ContextKey, Object> store = new HashMap<>();

    public void set(ContextKey key, Object value) {
        store.put(key, value);
    }

    @SuppressWarnings("unchecked")
    public <T> T get(ContextKey key) {
        return (T) store.get(key);
    }

    public boolean has(ContextKey key) {
        return store.containsKey(key) && store.get(key) != null;
    }

    public void clear() {
        store.clear();
    }

    public enum ContextKey {
        USERNAME,
        PASSWORD,
        PRODUCT_NAME,
        PRODUCT_PRICE,
        FIRST_NAME,
        LAST_NAME,
        POSTAL_CODE,
        ORDER_TOTAL,
        ERROR_MESSAGE
    }
}