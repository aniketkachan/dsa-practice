package com.capco;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache {

    private final LinkedHashMap<Integer, Integer> cache;
    private final int capacity;
    public LRUCache(int capacity) {
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    public int get(int key) {
        return cache.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        cache.put(key, value);
        evict();
    }

    private void evict(){
        if (cache.size() > this.capacity){
            cache.pollFirstEntry();
        }
    }
}
