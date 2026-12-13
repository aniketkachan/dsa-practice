package com.wise.practice.retry;

import java.util.Objects;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.random.RandomGenerator;

public class RetryExecutorV1 {

    private final int maxAttempts;
    private final long initialDelayMillis;
    private final long maxDelayMillis;

    public RetryExecutorV1(int maxAttempts,
                           long initialDelayMillis,
                           long maxDelayMillis) {
        if (maxAttempts < 1 || initialDelayMillis < 1 || maxDelayMillis< initialDelayMillis) {
            throw new IllegalArgumentException(
                    "Invalid Input");
        }
        this.maxAttempts = maxAttempts;
        this.initialDelayMillis = initialDelayMillis;
        this.maxDelayMillis = maxDelayMillis;
    }

    public <T> T execute(Callable<T> operation) throws Exception {
        Objects.requireNonNull(operation, "operation");
        Double delay = 0d;
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {

                return operation.call();
            } catch (RetryableException e) {

                if (attempt == maxAttempts) {
                    throw e;
                }
                delay = Math.min(maxDelayMillis, ( initialDelayMillis * (Math.pow(2, (attempt-1) ) ) ));
                RandomGenerator randomGenerator = new Random();
                long actualDelay = randomGenerator.nextLong( delay.longValue() + 1);
                System.out.println("Attempt " + attempt + " failed. Retrying after " + actualDelay + " ms");
                try {
                    Thread.sleep(actualDelay);
                } catch (InterruptedException interrupted) {
                    Thread.currentThread().interrupt();
                    throw interrupted;
                }
            }
        }
        // Unreachable for maxAttempts >= 1,
        // but required by Java compiler.
        throw new IllegalStateException("Unexpected retry state");
    }



}
