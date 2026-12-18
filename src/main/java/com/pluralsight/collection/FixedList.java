package com.pluralsight.collection;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FixedList<T> {
    private final List<T> items = new ArrayList<>();
    private final int maxSize;

    public FixedList(int maxSize) {
        if (maxSize < 0) {
            throw new IllegalArgumentException("Maximum size cannot be negative.");
        }
        this.maxSize = maxSize;
    }

    public void add(T item) {
        if (items.size() >= maxSize) {
            throw new IllegalStateException("The list is full.");
        }
        items.add(item);
    }

    public List<T> getItems() {
        return Collections.unmodifiableList(items);
    }
}