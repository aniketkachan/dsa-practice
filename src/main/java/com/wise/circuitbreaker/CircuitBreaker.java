package com.wise.circuitbreaker;

import java.time.Instant;

import java.time.Instant;

/**
 * A completely self-contained, single-file runnable version.
 * Paste this directly into your HackerRank environment.
 */
public class CircuitBreaker {

    public enum State {
        CLOSED, OPEN, HALF_OPEN
    }

    // Functional interface allowing operations that throw checked exceptions
    @FunctionalInterface
    public interface CheckedSupplier<T> {
        T get() throws Exception;
    }

    // Custom runtime exception thrown when the circuit breaker rejects traffic
    public static class CircuitBreakerOpenException extends RuntimeException {
        public CircuitBreakerOpenException(String message) {
            super(message);
        }
    }

    private final int failureThreshold;
    private final long retryTimeoutMillis;

    private State currentState = State.CLOSED;
    private int failureCount = 0;
    private Instant openStateStartTime;

    public CircuitBreaker(int failureThreshold, long retryTimeoutMillis) {
        if (failureThreshold <= 0) {
            throw new IllegalArgumentException("Failure threshold must be greater than 0");
        }
        this.failureThreshold = failureThreshold;
        this.retryTimeoutMillis = retryTimeoutMillis;
    }

    /**
     * Note the `<T>` before the return type `T`.
     * This explicitly declares the method-level generic type to the Java compiler.
     */
    public <T> T execute(CheckedSupplier<T> operation) throws Exception {
        evaluateStateTransitions();

        if (currentState == State.OPEN) {
            throw new CircuitBreakerOpenException("Circuit is OPEN. Request rejected.");
        }

        try {
            T result = operation.get();
            recordSuccess();
            return result;
        } catch (Exception e) {
            recordFailure();
            throw e;
        }
    }

    private void evaluateStateTransitions() {
        if (currentState == State.OPEN && openStateStartTime != null) {
            long elapsed = Instant.now().toEpochMilli() - openStateStartTime.toEpochMilli();
            if (elapsed >= retryTimeoutMillis) {
                transitionTo(State.HALF_OPEN);
            }
        }
    }

    private void recordSuccess() {
        if (currentState == State.HALF_OPEN) {
            transitionTo(State.CLOSED);
        }
    }

    private void recordFailure() {
        if (currentState == State.CLOSED) {
            failureCount++;
            if (failureCount >= failureThreshold) {
                transitionTo(State.OPEN);
            }
        } else if (currentState == State.HALF_OPEN) {
            transitionTo(State.OPEN);
        }
    }

    private void transitionTo(State newState) {
        System.out.println("[CircuitBreaker] " + currentState + " -> " + newState);
        this.currentState = newState;

        if (newState == State.OPEN) {
            this.openStateStartTime = Instant.now();
        } else if (newState == State.CLOSED || newState == State.HALF_OPEN) {
            this.openStateStartTime = null;
            if (newState == State.CLOSED) {
                this.failureCount = 0;
            }
        }
    }

    public State getCurrentState() {
        evaluateStateTransitions();
        return currentState;
    }

    // Local main method to simulate and test the breaker instantly
    public static void main(String[] args) {
        CircuitBreaker breaker = new CircuitBreaker(2, 1000); // 2 failures to trip, 1-second timeout

        // 1. Successful Call
        try {
            String val = breaker.execute(() -> "Success Data");
            System.out.println("Result: " + val);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // 2. Trigger 2 failures to force the breaker to trip OPEN
        for (int i = 0; i < 2; i++) {
            try {
                breaker.execute(() -> { throw new RuntimeException("Service Error"); });
            } catch (Exception e) {
                System.out.println("Execution failed as expected: " + e.getMessage());
            }
        }

        // 3. Attempt execution while OPEN (Will fast-fail instantly with CircuitBreakerOpenException)
        try {
            breaker.execute(() -> "Won't run");
        } catch (Exception e) {
            System.out.println("Caught open exception: " + e.getClass().getSimpleName());
        }
    }
}