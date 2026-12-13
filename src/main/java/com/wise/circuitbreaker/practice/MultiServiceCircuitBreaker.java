package com.wise.circuitbreaker.practice;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class MultiServiceCircuitBreaker {

    private final ConcurrentMap<String, ThreadSafeSWCircuitBreaker>
            breakers = new ConcurrentHashMap<>();

    private final int failureThreshold;
    private final long retryTimeoutMillis;
    private final long failureWindowMillis;

    public MultiServiceCircuitBreaker(
            int failureThreshold,
            long retryTimeoutMillis,
            long failureWindowMillis) {

        if (failureThreshold <= 0
                || retryTimeoutMillis <= 0
                || failureWindowMillis <= 0) {
            throw new IllegalArgumentException(
                    "Configuration values must be positive");
        }

        this.failureThreshold = failureThreshold;
        this.retryTimeoutMillis = retryTimeoutMillis;
        this.failureWindowMillis = failureWindowMillis;
    }

    public <T> T execute(
            String serviceName,
            ThreadSafeSWCircuitBreaker.CheckedSupplier<T> operation)
            throws Exception {

        ThreadSafeSWCircuitBreaker breaker =
                breakers.computeIfAbsent(
                        serviceName,
                        name -> new ThreadSafeSWCircuitBreaker(
                                failureThreshold,
                                retryTimeoutMillis,
                                failureWindowMillis
                        )
                );

        return breaker.execute(operation);
    }

    public ThreadSafeSWCircuitBreaker.State getState(
            String serviceName) {

        ThreadSafeSWCircuitBreaker breaker = breakers.get(serviceName);

        if (breaker == null) {
            return ThreadSafeSWCircuitBreaker.State.CLOSED;
        }
        return breaker.getCurrentState();
    }

    public int getFailureCount(String serviceName) {
        ThreadSafeSWCircuitBreaker breaker = breakers.get(serviceName);
        return breaker == null ? 0 : breaker.getFailureCount();
    }

    public static void main(String[] args) throws Exception {
        MultiServiceCircuitBreaker manager = new MultiServiceCircuitBreaker(
                3, 1000, 10_000);

        // 1. Three failures for Service B
        for (int i = 0; i < 3; i++) {
            try {
                manager.execute("ServiceB", () -> {
                    throw new RuntimeException("Service B failed");
                });
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }

        // 2. Service B should be OPEN
        System.out.println(
                "Service B: " + manager.getState("ServiceB"));

        // 3. Service C should still work
        String response = manager.execute(
                "ServiceC",
                () -> "Service C successful");

        System.out.println(response);

        // 4. Service C should be CLOSED
        System.out.println(
                "Service C: " + manager.getState("ServiceC"));

        // 5. Service B should reject new requests
        try {
            manager.execute("ServiceB", () -> "Should not execute");
        } catch (Exception e) {
            System.out.println(
                    "Service B rejected: " + e.getMessage());
        }

        // 6. Wait for retry timeout
        Thread.sleep(1100);

        // 7. Service B recovery
        String recovered = manager.execute(
                "ServiceB",
                () -> "Service B recovered");

        System.out.println(recovered);

        System.out.println(
                "Service B final state: "
                        + manager.getState("ServiceB"));
    }

}
