package com.capco;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LRUCacheTest {

    //1. Basic functionality
    @Test
    void shouldReturnValueForExistingKey() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);

        assertEquals(10, cache.get(1));
    }

    @Test
    void shouldReturnMinusOneForNonExistingKey() {
        LRUCache cache = new LRUCache(2);

        assertEquals(-1, cache.get(1));
    }

    @Test
    void shouldUpdateExistingValue() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(1, 20);

        assertEquals(20, cache.get(1));
    }

    //2. LRU eviction functionality
    @Test
    void shouldEvictLeastRecentlyUsedEntry() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);

        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
        assertEquals(30, cache.get(3));
    }

    @Test
    void shouldUpdateAccessOrderOnGet() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        cache.get(1);

        cache.put(3, 30);

        assertEquals(-1, cache.get(2));
        assertEquals(10, cache.get(1));
        assertEquals(30, cache.get(3));
    }

    @Test
    void shouldUpdateAccessOrderOnPut() {
        LRUCache cache = new LRUCache(2);

        cache.put(1, 10);
        cache.put(2, 20);

        cache.put(1, 100);

        cache.put(3, 30);

        assertEquals(-1, cache.get(2));
        assertEquals(100, cache.get(1));
        assertEquals(30, cache.get(3));
    }

    //3. Additional edge case — capacity of one
    @Test
    void shouldHandleCapacityOfOne() {
        LRUCache cache = new LRUCache(1);

        cache.put(1, 10);
        cache.put(2, 20);

        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
    }
}
