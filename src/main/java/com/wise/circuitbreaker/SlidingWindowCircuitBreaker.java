package com.wise.circuitbreaker;

import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public class SlidingWindowCircuitBreaker {

    public enum State { CLOSED, OPEN, HALF_OPEN }

    private static class ExecutionEvent {
        final long timestamp;
        final boolean isFailure;
        ExecutionEvent(long timestamp, boolean isFailure) {
            this.timestamp = timestamp;
            this.isFailure = isFailure;
        }

    }

    private final long windowLengthMs;
    private final int minRequestsForDecision;
    private final double failureRateThreshold;
    private final long cooldownPeriodMs;

    private final AtomicReference<State> currentState = new AtomicReference<>(State.CLOSED);
    private final ConcurrentLinkedQueue<ExecutionEvent> windowEvents = new ConcurrentLinkedQueue<>();

    private final AtomicInteger halfOpenSuccessCount = new AtomicInteger(0);
    private final int halfOpenRequiredSuccesses = 3;
    private final AtomicReference<Long> lastStateChangeTime = new AtomicReference<>(System.currentTimeMillis());

    public SlidingWindowCircuitBreaker(long windowLengthMs, int minRequestsForDecision, double failureRateThreshold, long cooldownPeriodMs) {
        this.windowLengthMs = windowLengthMs;
        this.minRequestsForDecision = minRequestsForDecision;
        this.failureRateThreshold = failureRateThreshold;
        this.cooldownPeriodMs = cooldownPeriodMs;
    }

    public boolean allowRequest() {
        evaluateStateTransitions();
        return currentState.get() != State.OPEN;
    }

    public void recordSuccess() {
        long now = System.currentTimeMillis();
        State state = currentState.get();
        if (state == State.HALF_OPEN) {
            if (halfOpenSuccessCount.incrementAndGet() >= halfOpenRequiredSuccesses) {
                transitionTo(State.CLOSED);
            }
        } else if (state == State.CLOSED) {
            windowEvents.add(new ExecutionEvent(now, false));
            checkFailureRateAndTrip(now);
        }

    }

    public void recordFailure() {
        long now = System.currentTimeMillis();
        State state = currentState.get();
        if (state == State.CLOSED) {
            windowEvents.add(new ExecutionEvent(now, true));
            checkFailureRateAndTrip(now);
        } else if (state == State.HALF_OPEN) {
            transitionTo(State.OPEN);
        }

    }

    private void evaluateStateTransitions() {
        if (currentState.get() == State.OPEN) {
            long stateAge = System.currentTimeMillis() - lastStateChangeTime.get();
            if (stateAge >= cooldownPeriodMs) {
                if (currentState.compareAndSet(State.OPEN, State.HALF_OPEN)) {
                    lastStateChangeTime.set(System.currentTimeMillis());
                    halfOpenSuccessCount.set(0);
                    windowEvents.clear();
                }
            }
        }
    }

    private void checkFailureRateAndTrip(long now) {
        long windowBoundary = now - windowLengthMs;
        while (!windowEvents.isEmpty() && windowEvents.peek().timestamp < windowBoundary) {
            windowEvents.poll();
        }
        int totalRequests = 0;
        int totalFailures = 0;

        for (ExecutionEvent event : windowEvents) {
            if (event.timestamp >= windowBoundary) {
                totalRequests++;
                if (event.isFailure) {
                    totalFailures++;
                }
            }
        }

        if (totalRequests >= minRequestsForDecision) {
            double currentFailureRate = (double) totalFailures / totalRequests;
            if (currentFailureRate >= failureRateThreshold) {
                transitionTo(State.OPEN);
            }
        }

    }

    private void transitionTo(State newState) {
        State oldState = currentState.get();
        if (currentState.compareAndSet(oldState, newState)) {
            lastStateChangeTime.set(System.currentTimeMillis());
            System.out.println("  [SYSTEM STATE CHANGE] >>> " + oldState + " -> " + newState);
            if (newState == State.OPEN) {
                windowEvents.clear();
            }
        }
    }

    public State getCurrentState() {
        return currentState.get();
    }

    // --- TEST HARNESS & SIMULATION ---
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Starting Wise-style Circuit Breaker Concurrent Simulation...\n");
// 10s sliding window, minimum 5 requests to make a decision, 60% failure threshold, 2s cooldown
        SlidingWindowCircuitBreaker circuitBreaker = new SlidingWindowCircuitBreaker(10000, 5, 0.60, 2000);
        ExecutorService executor = Executors.newFixedThreadPool(4);

// Phase 1: Simulate high volume of healthy traffic
        System.out.println("--- PHASE 1: Executing 5 healthy requests ---");
        for (int i = 0; i < 5; i++) {
            executor.submit(() -> executeMockTransaction(circuitBreaker, false));
        }
        Thread.sleep(500);

// Phase 2: Simulate sudden system degradation (Heavy failure rate > 60%)
        System.out.println("\n--- PHASE 2: Injecting high failure rate to trip circuit ---");
        for (int i = 0; i < 8; i++) {
            final boolean clearFailure = (i < 6); // 6 failures out of 8 requests = 75% failure rate
            executor.submit(() -> executeMockTransaction(circuitBreaker, clearFailure));
        }
        Thread.sleep(500); // Give threads a moment to log outputs

// Phase 3: Verify the circuit blocks incoming requests immediately
        System.out.println("\n--- PHASE 3: Attempting calls while circuit is OPEN ---");
        for (int i = 0; i < 3; i++) {
            executeMockTransaction(circuitBreaker, false);
        }

// Phase 4: Wait for the 2-second cooldown period to trigger HALF_OPEN
        System.out.println("\n--- PHASE 4: Waiting out the 2-second cooldown... ---");
        Thread.sleep(2200);

// This call will evaluate the state and push it into HALF_OPEN
        circuitBreaker.allowRequest();
        System.out.println("Current active state: " + circuitBreaker.getCurrentState());

// Phase 5: Execute successful operations to prove recovery back to CLOSED
        System.out.println("\n--- PHASE 5: Executing the required successful trail requests ---");
        for (int i = 0; i < 3; i++) {
            executeMockTransaction(circuitBreaker, false);
        }

        System.out.println("\nSimulation complete. Final state: " + circuitBreaker.getCurrentState());
        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

    }

    private static void executeMockTransaction(SlidingWindowCircuitBreaker cb, boolean simulateFailure) {
        String threadName = Thread.currentThread().getName();
        if (cb.allowRequest()) {
            if (simulateFailure) {
                System.out.println(threadName + ": Processing... API call failed!");
                cb.recordFailure();
            } else {
                System.out.println(threadName + ": Processing... API call succeeded!");
                cb.recordSuccess();
            }
        } else {
            System.out.println(threadName + ": [Short-Circuited] Request blocked by Circuit Breaker!");
        }
    }

}