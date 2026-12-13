package com.wise.circuitbreaker.practice;

import java.time.Instant;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.locks.ReentrantLock;

public class ThreadSafeSWCircuitBreaker {

    public enum State {
        CLOSED, OPEN, HALF_OPEN
    }

    private final int failureThreshold;
    private final long retryTimeOutMillis;
    private final long failureWindowMillis;

    private final ReentrantLock lock = new ReentrantLock();
    private final Deque<Long> failureTimestamps = new ArrayDeque<>();

    private State currentState = State.CLOSED;
    private Instant openStateStartTime;

    // Only one request can execute in HALF_OPEN.
    private boolean halfOpenProbeInProgress = false;

    // Identifies the current state generation.
    private long generation = 0;

    public ThreadSafeSWCircuitBreaker(
            int failureThreshold,
            long retryTimeOutMillis,
            long failureWindowMillis) {

        if (failureThreshold <= 0
                || retryTimeOutMillis <= 0
                || failureWindowMillis <= 0) {
            throw new IllegalArgumentException(
                    "All configuration values must be positive");
        }

        this.failureThreshold = failureThreshold;
        this.retryTimeOutMillis = retryTimeOutMillis;
        this.failureWindowMillis = failureWindowMillis;
    }

    @FunctionalInterface
    public interface CheckedSupplier<T> {
        T get() throws Exception;
    }

    public static class CircuitBreakerPracticeException
            extends RuntimeException {

        public CircuitBreakerPracticeException(String message) {
            super(message);
        }
    }

    public <T> T execute(CheckedSupplier<T> operation)
            throws Exception {

        long requestGeneration;

        // STEP 1: Lock while checking state.
        lock.lock();
        try {
            evaluateStateTransition();

            if (currentState == State.OPEN) {
                throw new CircuitBreakerPracticeException(
                        "Circuit is OPEN. Request rejected.");
            }

            if (currentState == State.HALF_OPEN) {

                if (halfOpenProbeInProgress) {
                    throw new CircuitBreakerPracticeException(
                            "HALF_OPEN probe already in progress.");
                }

                halfOpenProbeInProgress = true;
            }

            requestGeneration = generation;

        } finally {
            lock.unlock();
        }

        // STEP 2: Execute outside the lock.
        try {
            T result = operation.get();

            recordSuccess(requestGeneration);
            return result;

        } catch (Exception e) {
            recordFailure(requestGeneration);
            throw e;
        }
    }

    private void recordFailure(long requestGeneration) {

        lock.lock();
        try {
            // Ignore results from an earlier state generation.
            if (requestGeneration != generation) {
                return;
            }

            if (currentState == State.HALF_OPEN) {
                transitionTo(State.OPEN);
                return;
            }

            if (currentState != State.CLOSED) {
                return;
            }

            long now = System.currentTimeMillis();

            // Remove expired failure timestamps.
            while (!failureTimestamps.isEmpty()
                    && now - failureTimestamps.peekFirst()
                    >= failureWindowMillis) {

                failureTimestamps.removeFirst();
            }

            // Record the current failure.
            failureTimestamps.addLast(now);
            System.out.println("Failure count: " + failureTimestamps.size() );
            if (failureTimestamps.size() >= failureThreshold) {
                transitionTo(State.OPEN);
            }

        } finally {
            lock.unlock();
        }
    }

    private void recordSuccess(long requestGeneration) {

        lock.lock();
        try {
            if (requestGeneration != generation) {
                return;
            }

            if (currentState == State.HALF_OPEN) {
                transitionTo(State.CLOSED);
            }

            // Successful CLOSED requests do not clear
            // the rolling-window failure history.

        } finally {
            lock.unlock();
        }
    }

    // Called only while holding the lock.
    private void evaluateStateTransition() {

        if (currentState == State.OPEN
                && openStateStartTime != null) {

            long elapsed =
                    Instant.now().toEpochMilli()
                            - openStateStartTime.toEpochMilli();

            if (elapsed >= retryTimeOutMillis) {
                transitionTo(State.HALF_OPEN);
            }
        }
    }

    // Called only while holding the lock.
    private void transitionTo(State newState) {

        System.out.println(
                "[CircuitBreaker] " + currentState
                        + " --> " + newState);

        currentState = newState;
        generation++;

        if (newState == State.OPEN) {

            openStateStartTime = Instant.now();
            halfOpenProbeInProgress = false;

        } else if (newState == State.HALF_OPEN) {

            openStateStartTime = null;
            halfOpenProbeInProgress = false;

        } else if (newState == State.CLOSED) {

            openStateStartTime = null;
            halfOpenProbeInProgress = false;
            failureTimestamps.clear();
        }
    }

    public State getCurrentState() {

        lock.lock();
        try {
            evaluateStateTransition();
            return currentState;
        } finally {
            lock.unlock();
        }
    }

    public int getFailureCount() {

        lock.lock();
        try {
            long now = System.currentTimeMillis();

            while (!failureTimestamps.isEmpty()
                    && ((now - failureTimestamps.peekFirst())
                    >= failureWindowMillis)) {
                failureTimestamps.pollFirst();
            }

            return failureTimestamps.size();
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {

        ThreadSafeSWCircuitBreaker breaker = new ThreadSafeSWCircuitBreaker(3, 1000, 10_000);

        // 1. Successful call
        try {
            String result =breaker.execute(() -> "Success Data");
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // 2. Trigger three failures.
        for (int i = 0; i < 3; i++) {
            try {
                breaker.execute(() -> {
                    throw new RuntimeException("Service Error");
                });
            } catch (Exception e) {
                System.out.println("Execution failed: " + e.getMessage());
            }
        }

        // 3. Circuit is OPEN.
        try {
            breaker.execute(() -> "Won't run");
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // 4. Wait for retry timeout.
        Thread.sleep(1100);

        // 5. Test recovery in HALF_OPEN.
        try {
            String result =  breaker.execute(() -> "Service Recovered");
            System.out.println("Result: " + result);
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }

        System.out.println("Final State: " + breaker.getCurrentState());
    }
}
