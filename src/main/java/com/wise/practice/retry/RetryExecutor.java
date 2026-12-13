package com.wise.practice.retry;

import java.util.Objects;
import java.util.concurrent.*;

public class RetryExecutor {

    private final int maxAttempts;
    public RetryExecutor(int maxAttempts) {
        if (maxAttempts < 1) {
            throw new IllegalArgumentException(
                    "maxAttempts must be positive");
        }
        this.maxAttempts = maxAttempts;
    }

    public <T> T execute(Callable<T> operation) throws Exception {
        // Implement here
        Objects.requireNonNull(operation, "operation");
        for (int attempt = 1; attempt <= maxAttempts; attempt++) {
            try {
                return operation.call();
            } catch (RetryableException e) {

                if (attempt == maxAttempts) {
                    throw e;
                }
                System.out.println("Attempt " + attempt + " failed. Retrying...");
            }
        }
        // Unreachable for maxAttempts >= 1,
        // but required by Java compiler.
        throw new IllegalStateException("Unexpected retry state");
    }



}
