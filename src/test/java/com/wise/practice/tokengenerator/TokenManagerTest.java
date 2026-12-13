package com.wise.practice.tokengenerator;

import com.wise.practice.tokenmanager.AccessToken;
import com.wise.practice.tokenmanager.TokenManager;
import com.wise.practice.tokenmanager.TokenProvider;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;
        import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.*;

class TokenManagerTest {

    private AtomicInteger providerCalls;
    private MutableClock clock;

    @BeforeEach
    void setUp() {
        providerCalls = new AtomicInteger();
        clock = new MutableClock(
                Instant.parse("2026-01-01T10:00:00Z"));
    }

    @Test
    void shouldFetchTokenOnFirstRequest() throws Exception {

        TokenProvider provider = () -> {
            providerCalls.incrementAndGet();
            return new AccessToken("token-A", 60);
        };

        TokenManager manager = new TokenManager(provider, clock);

        assertEquals("token-A", manager.getToken());
        assertEquals(1, providerCalls.get());
    }

    @Test
    void shouldReuseCachedTokenBeforeRefreshWindow() throws Exception {

        TokenProvider provider = () -> {
            providerCalls.incrementAndGet();
            return new AccessToken("token-A", 60);
        };

        TokenManager manager = new TokenManager(provider, clock);

        assertEquals("token-A", manager.getToken());

        clock.advanceSeconds(49);

        assertEquals("token-A", manager.getToken());
        assertEquals(1, providerCalls.get());
    }

    @Test
    void shouldRefreshTokenAtExactly50Seconds() throws Exception {

        TokenProvider provider = () -> {
            int call = providerCalls.incrementAndGet();
            return new AccessToken("token-" + call, 60);
        };

        TokenManager manager = new TokenManager(provider, clock);

        assertEquals("token-1", manager.getToken());

        clock.advanceSeconds(50);

        assertEquals("token-2", manager.getToken());
        assertEquals(2, providerCalls.get());
    }

    @Test
    void shouldRejectInvalidToken() {

        TokenProvider provider = () ->
                new AccessToken("   ", 60);

        TokenManager manager = new TokenManager(provider, clock);

        assertThrows(IllegalArgumentException.class,
                manager::getToken);

        assertThrows(IllegalArgumentException.class, () -> manager.getToken());
    }

    @Test
    void shouldRejectZeroExpiry() {

        TokenProvider provider = () ->
                new AccessToken("token-A", 0);

        TokenManager manager = new TokenManager(provider, clock);

        assertThrows(IllegalArgumentException.class,
                manager::getToken);
    }

    @Test
    void shouldPropagateProviderFailure() {

        TokenProvider provider = () -> {
            throw new Exception("OAuth service unavailable");
        };

        TokenManager manager = new TokenManager(provider, clock);

        TokenManager.TokenProviderException exception =
                assertThrows(
                        TokenManager.TokenProviderException.class,
                        manager::getToken);

        assertNotNull(exception.getCause());
        assertEquals("OAuth service unavailable",
                exception.getCause().getMessage());
    }

    @Test
    void shouldRecoverAfterProviderFailure() throws Exception {

        TokenProvider provider = () -> {
            int call = providerCalls.incrementAndGet();

            if (call == 1) {
                throw new Exception("Temporary provider failure");
            }

            return new AccessToken("recovered-token", 60);
        };

        TokenManager manager = new TokenManager(provider, clock);

        assertThrows(
                TokenManager.TokenProviderException.class,
                manager::getToken);

        assertEquals("recovered-token", manager.getToken());
        assertEquals(2, providerCalls.get());
    }

    @Test
    void shouldFetchTokenOnlyOnceForConcurrentRequests()
            throws Exception {

        int threadCount = 20;

        TokenProvider provider = () -> {
            providerCalls.incrementAndGet();

            // Simulate a slow external provider
            Thread.sleep(100);

            return new AccessToken("shared-token", 60);
        };

        TokenManager manager = new TokenManager(provider, clock);

        ExecutorService executor =
                Executors.newFixedThreadPool(threadCount);

        CountDownLatch startLatch = new CountDownLatch(1);

        List<Future<String>> futures = new ArrayList<>();

        try {
            for (int i = 0; i < threadCount; i++) {

                futures.add(executor.submit(() -> {
                    startLatch.await();
                    return manager.getToken();
                }));
            }

            startLatch.countDown();

            for (Future<String> future : futures) {
                assertEquals(
                        "shared-token",
                        future.get(5, TimeUnit.SECONDS));
            }

            assertEquals(1, providerCalls.get());

        } finally {
            executor.shutdownNow();
        }
    }

    // Controllable clock for deterministic tests
    private static class MutableClock extends Clock {

        private Instant instant;

        MutableClock(Instant instant) {
            this.instant = instant;
        }

        void advanceSeconds(long seconds) {
            instant = instant.plusSeconds(seconds);
        }

        @Override
        public ZoneId getZone() {
            return ZoneOffset.UTC;
        }

        @Override
        public Clock withZone(ZoneId zone) {
            return Clock.fixed(instant, zone);
        }

        @Override
        public Instant instant() {
            return instant;
        }
    }
}
