package com.wise.practice.ratelimiter;

import java.time.Clock;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

public class SlidingWindowRateLimiter implements  RateLimiter{

    private final int maxRequests;
    private final long windowMillis;
    private final Clock clock;

    private final ConcurrentHashMap<String, Deque<Long>> requestHistory =
            new ConcurrentHashMap<>();
    public SlidingWindowRateLimiter(
            int maxRequests,
            long windowMillis) {
        /// Validate and initialise
        if (maxRequests <= 0){
            throw new IllegalArgumentException("Invalid maxRequest");
        }
        if (windowMillis <= 0){
            throw new IllegalArgumentException("Invalid windowMillis");
        }
        this.maxRequests = maxRequests;
        this.windowMillis = windowMillis;
        clock = Clock.systemUTC();
    }

    @Override
    public boolean allowRequest(String clientId) {
        if (clientId == null || clientId.isBlank()) {
            throw new IllegalArgumentException("Invalid clientId");
        }

        AtomicBoolean allowed = new AtomicBoolean(false);

        requestHistory.compute(clientId, (client, existingQueue) -> {

            // 1. Get current time
            long currentTimeMillis = clock.millis();

            if (existingQueue == null) {
                existingQueue = new ArrayDeque<>();
            }

            while (!existingQueue.isEmpty()
                    && existingQueue.peekFirst() <= (currentTimeMillis - windowMillis)) {
                existingQueue.pollFirst();
            }

            if (existingQueue.size() < maxRequests) {
                existingQueue.addLast(currentTimeMillis);
                allowed.set(true);
            }
            return existingQueue;
        });

        return allowed.get();
    }
}
