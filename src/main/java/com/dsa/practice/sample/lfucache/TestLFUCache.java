package com.dsa.practice.sample.lfucache;

public class TestLFUCache {
    public static void main(String[] args) {
        LFUCache cache = new LFUCache(2);

        cache.put(1, 1);
        cache.put(2, 2);

        System.out.println(cache.get(1)+" ");
        

    }
}
