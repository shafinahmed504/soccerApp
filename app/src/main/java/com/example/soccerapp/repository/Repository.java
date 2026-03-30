package com.example.soccerapp.repository;



import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import com.example.soccerapp.model.SoccerEntity;

public class Repository<T extends SoccerEntity> {

    protected List<T> items = new ArrayList<>();

    // Add item
    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        items.add(item);
    }

    // Get all items
    public List<T> getAll() {
        return items;
    }

    // 🔥 Lambda filtering (VERY IMPORTANT)
    public List<T> filter(Predicate<T> predicate) {
        return items.stream()
                .filter(predicate)
                .collect(Collectors.toList());
    }
}