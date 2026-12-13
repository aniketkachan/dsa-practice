package com.wise.practice.paymenteventprocessor;

public record PaymentEvent(String eventId,
                           String paymentId,
                           PaymentStatus status,
                           long sequenceNumber) {
}
