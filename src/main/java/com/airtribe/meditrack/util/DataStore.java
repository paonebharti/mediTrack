package com.airtribe.meditrack.util;

import java.util.*;

public class DataStore<T> {

    private Map<Integer, T> store = new HashMap<>();

    public void save(Integer id, T value) {
        store.put(id, value);
    }

    public T findById(Integer id) {
        return store.get(id);
    }

    public List<T> findAll() {
        return new ArrayList<>(store.values());
    }

    public void delete(Integer id) {
        store.remove(id);
    }

    public Collection<T> values() {
        return store.values();
    }
}