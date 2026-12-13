package com.capco;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class LRUCacheV1Test {

    //1. Basic functionality
    @Test
    void shouldReturnValueForExistingKey() {
        LRUCacheV1 cache = new LRUCacheV1(2);

        cache.put(1, 10);

        assertEquals(10, cache.get(1));
    }

    @Test
    void shouldReturnMinusOneForNonExistingKey() {
        LRUCacheV1 cache = new LRUCacheV1(2);

        assertEquals(-1, cache.get(1));
    }

    @Test
    void shouldUpdateExistingValue() {
        LRUCacheV1 cache = new LRUCacheV1(2);

        cache.put(1, 10);
        cache.put(1, 20);

        assertEquals(20, cache.get(1));
    }

    //2. LRU eviction functionality
    @Test
    void shouldEvictLeastRecentlyUsedEntry() {
        LRUCacheV1 cache = new LRUCacheV1(2);

        cache.put(1, 10);
        cache.put(2, 20);
        cache.put(3, 30);

        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
        assertEquals(30, cache.get(3));
    }

    @Test
    void shouldUpdateAccessOrderOnGet() {
        LRUCacheV1 cache = new LRUCacheV1(2);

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
        LRUCacheV1 cache = new LRUCacheV1(2);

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
        LRUCacheV1 cache = new LRUCacheV1(1);

        cache.put(1, 10);
        cache.put(2, 20);

        assertEquals(-1, cache.get(1));
        assertEquals(20, cache.get(2));
    }
}
