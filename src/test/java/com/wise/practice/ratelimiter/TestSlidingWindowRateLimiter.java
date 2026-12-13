package com.wise.practice.ratelimiter;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestSlidingWindowRateLimiter {

    @Test
    void shouldAllowOnlyThreeConcurrentRequests(){

        SlidingWindowRateLimiter rateLimiter = new SlidingWindowRateLimiter(3, 10_000);

        int threadCnt = 20;
        AtomicInteger counter = new AtomicInteger(0);
        ExecutorService executor = Executors.newFixedThreadPool(threadCnt);

        List<Future<Boolean>> futures = new ArrayList<>();
        CountDownLatch downLatch = new CountDownLatch(1);

        for (int i = 0; i < threadCnt; i++){
            futures.add( executor.submit(
                    () -> {
                        downLatch.await();
                        boolean b = rateLimiter.allowRequest("client-A");
                        if(b) {
                            counter.incrementAndGet();
                        }
                        return b;
                    }
            ) );
        }


        downLatch.countDown();
        int cnt = 0;
        for (Future<Boolean> future: futures){
            try {
                if(future.get().booleanValue()){
                    cnt = cnt + 1;
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            } catch (ExecutionException e) {
                throw new RuntimeException(e);
            }
        }
        System.out.println(cnt);
        assertEquals(3, cnt);
        assertEquals(3, counter.get());
    }
}
