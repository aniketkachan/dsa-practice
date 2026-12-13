package com.capco;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCacheV1 {

    private final LinkedHashMap<Integer, Integer> cache;
    private final int capacity;
    public LRUCacheV1(int capacity) {
        this.cache = new LinkedHashMap<>(capacity, 0.75f, true){

            @Override
            protected boolean removeEldestEntry(Map.Entry<Integer, Integer> eldest) {
                return cache.size() > capacity;
            }

        };
        this.capacity = capacity;
    }

    public int get(int key) {
        return cache.getOrDefault(key, -1);
    }

    public void put(int key, int value) {
        cache.put(key, value);
        //evict();
    }

    private void evict(){
        if (cache.size() > this.capacity){
            cache.pollFirstEntry();
        }
    }
}
