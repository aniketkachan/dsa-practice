package com.wise.practice.paymenteventprocessor;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class PaymentEventProcessorTest {

    private PaymentEventProcessor processor;

    @BeforeEach
    void setUp() {
        processor = new PaymentEventProcessor();
    }


        @Test
        void shouldProcessValidTransitions() {

            assertTrue(processor.processEvent(
                    new PaymentEvent("E1", "P100", PaymentStatus.PENDING, 1)));

            assertTrue(processor.processEvent(
                    new PaymentEvent("E2", "P100", PaymentStatus.PROCESSING, 2)));

            assertTrue(processor.processEvent(
                    new PaymentEvent("E3", "P100", PaymentStatus.SUCCESS, 3)));

            assertEquals(PaymentStatus.SUCCESS,
                    processor.getStatus("P100"));
        }

        @Test
        void shouldRejectPaymentStartingWithSuccess() {

            assertFalse(processor.processEvent(
                    new PaymentEvent("E1", "P100", PaymentStatus.SUCCESS, 1)));

            assertNull(processor.getStatus("P100"));
        }

        @Test
        void shouldRejectInvalidTransition() {

            processor.processEvent(
                    new PaymentEvent("E1", "P100", PaymentStatus.PENDING, 1));

            assertFalse(processor.processEvent(
                    new PaymentEvent("E2", "P100", PaymentStatus.SUCCESS, 2)));

            assertEquals(PaymentStatus.PENDING,
                    processor.getStatus("P100"));
        }

        @Test
        void shouldNotChangeTerminalStatus() {

            processor.processEvent(
                    new PaymentEvent("E1", "P100", PaymentStatus.PENDING, 1));

            processor.processEvent(
                    new PaymentEvent("E2", "P100", PaymentStatus.PROCESSING, 2));

            processor.processEvent(
                    new PaymentEvent("E3", "P100", PaymentStatus.SUCCESS, 3));

            assertFalse(processor.processEvent(
                    new PaymentEvent("E4", "P100", PaymentStatus.FAILED, 4)));

            assertEquals(PaymentStatus.SUCCESS,
                    processor.getStatus("P100"));
        }

        @Test
        void shouldRejectDuplicateStatusEvent() {

            processor.processEvent(
                    new PaymentEvent("E1", "P100", PaymentStatus.PENDING, 1));

            assertFalse(processor.processEvent(
                    new PaymentEvent("E1", "P100", PaymentStatus.PENDING, 1)));

            assertEquals(PaymentStatus.PENDING,
                    processor.getStatus("P100"));
        }

        @Test
        void shouldRejectInvalidEvent() {

            assertFalse(processor.processEvent(null));

            assertFalse(processor.processEvent(
                    new PaymentEvent("", "P100", PaymentStatus.PENDING, 1)));

            assertFalse(processor.processEvent(
                    new PaymentEvent("E1", null, PaymentStatus.PENDING, 1)));

            assertFalse(processor.processEvent(
                    new PaymentEvent("E1", "P100", null, 1)));
        }



}
