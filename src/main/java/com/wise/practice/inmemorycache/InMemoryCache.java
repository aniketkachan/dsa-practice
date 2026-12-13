package com.wise.practice.inmemorycache;


import java.time.Clock;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;

public class InMemoryCache<K, V> {

    private final LinkedHashMap<K, CacheEntry<V>> cache = new LinkedHashMap<>();
    private final long ttlMillis;
    private final Clock clock;
    private final int capacity;
    private final ReentrantLock lock = new ReentrantLock();

    public InMemoryCache(int capacity, long ttlMillis, Clock clock) {
        if (ttlMillis <= 0 || clock == null || capacity <=0){
            throw new IllegalArgumentException("Invalid Argument");
        }
        this.ttlMillis = ttlMillis;
        this.clock = clock;
        this.capacity = capacity;
    }

    public void put(K key, V value) {
        lock.lock();
        try{
            CacheEntry<V> entry = new CacheEntry<>(
                    value,
                    clock.millis() + ttlMillis
            );

            // Most recently used at the beginning
            cache.putFirst(key, entry);
            while (size() > capacity){
                cache.pollLastEntry();
            }
        }finally {
            lock.unlock();
        }

    }

    public V get(K key) {
        lock.lock();
        try{
            CacheEntry<V> vCacheEntry = cache.get(key);
            if (vCacheEntry == null){
                return null;
            }
            if (vCacheEntry.expiresAt <= clock.millis()){
                remove(key);
                return  null;
            }
            // Move accessed entry to most recently used
            cache.putFirst(key, vCacheEntry);
            return vCacheEntry.value;
        }finally {
            lock.unlock();
        }


    }

    public void remove(K key) {
        lock.lock();
        try {
            cache.remove(key);
        }finally {
            lock.unlock();
        }
    }

    public int size() {
        lock.lock();
        try {
            removeExpiredEntries();
            return cache.size();
        }finally {
            lock.unlock();
        }

    }

    private void removeExpiredEntries() {
        long now = clock.millis();

        cache.entrySet().removeIf(
                entry -> entry.getValue().expiresAt <= now
        );
    }

    private static class CacheEntry<V> {
        private final V value;
        private final long expiresAt;

        CacheEntry(V value, long expiresAt) {
            this.value = value;
            this.expiresAt = expiresAt;
        }
    }
}
