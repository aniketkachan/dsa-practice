package com.wise.practice.paymenteventprocessor;

import org.junit.jupiter.api.Test;

import java.util.concurrent.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PaymentEventProcessorTestV1 {


    @Test
    void shouldProcessConcurrentOutOfOrderEvents()
            throws Exception {

        PaymentEventProcessorV3 processor =
                new PaymentEventProcessorV3();

        // Sequence 1 is already processed
        assertTrue(processor.processEvent(
                new PaymentEvent(
                        "E1", "P100", PaymentStatus.PENDING, 1)));

        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        CountDownLatch startLatch =
                new CountDownLatch(1);

        try {
            Future<Boolean> processing =
                    executor.submit(() -> {
                        startLatch.await();

                        return processor.processEvent(
                                new PaymentEvent(
                                        "E2", "P100",
                                        PaymentStatus.PROCESSING, 2));
                    });

            Future<Boolean> duplicate =
                    executor.submit(() -> {
                        startLatch.await();

                        return processor.processEvent(
                                new PaymentEvent(
                                        "E1", "P100", PaymentStatus.PENDING, 1));
                    });

            Future<Boolean> success =
                    executor.submit(() -> {
                        startLatch.await();

                        return processor.processEvent(
                                new PaymentEvent(
                                        "E3", "P100",
                                        PaymentStatus.SUCCESS, 3));
                    });

            startLatch.countDown();


            processing.get(5, TimeUnit.SECONDS);
            duplicate.get(5, TimeUnit.SECONDS);
            success.get(5, TimeUnit.SECONDS);

            assertEquals(
                    PaymentStatus.SUCCESS,
                    processor.getStatus("P100")
            );

        } finally {
            startLatch.countDown();
            executor.shutdownNow();
        }
    }

}
