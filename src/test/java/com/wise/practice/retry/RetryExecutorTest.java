package com.wise.practice.retry;

import org.junit.jupiter.api.Test;

import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class RetryExecutorTest {

    @Test
    void shouldSucceedOnFirstAttempt() throws Exception {
        RetryExecutor retryExecutor = new RetryExecutor(3);
        AtomicInteger calls = new AtomicInteger();

        String result = retryExecutor.execute(() -> {
            calls.incrementAndGet();
            return "SUCCESS";
        });

        assertEquals("SUCCESS", result);
        assertEquals(1, calls.get());
    }

    @Test
    void shouldRetryAndEventuallySucceed() throws Exception {

        RetryExecutor executor = new RetryExecutor(3);
        AtomicInteger calls = new AtomicInteger();

        String result = executor.execute(() -> {

            int attempt = calls.incrementAndGet();

            if (attempt < 3) {
                throw new RetryableException("Temporary failure");
            }

            return "SUCCESS";
        });

        assertEquals("SUCCESS", result);
        assertEquals(3, calls.get());
    }

    @Test
    void shouldStopAfterMaxAttempts() {

        RetryExecutor executor = new RetryExecutor(3);
        AtomicInteger calls = new AtomicInteger();

        assertThrows(RetryableException.class, () -> {
                    executor.execute( () -> {
                        calls.incrementAndGet();
                        throw new RetryableException("Provider Unavailable");
                    });
                }
        );

        assertEquals(3, calls.get());
    }

    @Test
    void shouldNotRetryNonRetryableException() {
        RetryExecutor executor = new RetryExecutor(3);
        AtomicInteger calls = new AtomicInteger();

        assertThrows (IllegalArgumentException.class, () -> {

            executor.execute(() -> {
               calls.incrementAndGet();
               throw new IllegalArgumentException("Invalid Request");
            });
        });

        assertEquals(1, calls.get());

    }
}
