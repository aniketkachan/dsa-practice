package com.wise.practice.paymenteventprocessor;

import java.awt.datatransfer.Transferable;
import java.util.*;

public class PaymentEventProcessor {

    private final Map<String, PaymentStatus> paymentStatuses = new HashMap<>();


    private static final Map<PaymentStatus, Set<PaymentStatus>> ALLOWED_TRANSITIONS = new EnumMap<>(PaymentStatus.class);
    static {
        ALLOWED_TRANSITIONS.put(PaymentStatus.PENDING, EnumSet.of( PaymentStatus.PROCESSING));
        ALLOWED_TRANSITIONS.put(PaymentStatus.PROCESSING, EnumSet.of( PaymentStatus.SUCCESS, PaymentStatus.FAILED));
        ALLOWED_TRANSITIONS.put(PaymentStatus.SUCCESS, EnumSet.noneOf(PaymentStatus.class));
        ALLOWED_TRANSITIONS.put(PaymentStatus.FAILED, EnumSet.noneOf(PaymentStatus.class));
    }

    public boolean processEvent(PaymentEvent event) {
        // 1. validation
        if (event == null
                || event.eventId() == null || event.eventId().trim().isEmpty()
                || event.paymentId() == null || event.paymentId().trim().isBlank()
                || event.status() == null ){
            return false;
        }

        String paymentId = event.paymentId();
        String eventId = event.eventId();
        PaymentStatus newStatus = event.status();

        // Get current status
        PaymentStatus paymentStatus = paymentStatuses.get(paymentId);
        if (paymentStatus == null){

            // For new payment only Pending payment is accepted
            if (newStatus != PaymentStatus.PENDING){
                return false;
            }
            paymentStatuses.put(paymentId, PaymentStatus.PENDING);
            return true;
        }

        // Validate state transition
        Set<PaymentStatus> transitionsSet = ALLOWED_TRANSITIONS.get(paymentStatus);
        if (!transitionsSet.contains(newStatus)){
            return false;
        }
        // Update payment status
        paymentStatuses.put(paymentId, newStatus);
        return true;
    }

    public PaymentStatus getStatus(String paymentId) {
        return paymentStatuses.get(paymentId);
    }


}
