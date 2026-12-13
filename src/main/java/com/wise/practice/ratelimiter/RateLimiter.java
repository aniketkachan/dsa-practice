package com.wise.practice.ratelimiter;

public interface RateLimiter {
    boolean allowRequest(String clientId);

}
