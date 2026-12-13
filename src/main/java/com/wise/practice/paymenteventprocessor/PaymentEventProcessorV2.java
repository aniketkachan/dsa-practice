package com.wise.practice.paymenteventprocessor;

import java.util.*;

public class PaymentEventProcessorV2 {

    private final Map<String, PaymentState> payments =
            new HashMap<>();

    // Allowed state transitions
    private static final Map<PaymentStatus, Set<PaymentStatus>> ALLOWED_TRANSITIONS = new EnumMap<>(PaymentStatus.class);

    static {
        ALLOWED_TRANSITIONS.put(PaymentStatus.PENDING, EnumSet.of(PaymentStatus.PROCESSING));
        ALLOWED_TRANSITIONS.put(PaymentStatus.PROCESSING, EnumSet.of(PaymentStatus.SUCCESS, PaymentStatus.FAILED));
        ALLOWED_TRANSITIONS.put(PaymentStatus.SUCCESS, EnumSet.noneOf(PaymentStatus.class));
        ALLOWED_TRANSITIONS.put( PaymentStatus.FAILED, EnumSet.noneOf(PaymentStatus.class));
    }

    public boolean processEvent(PaymentEvent event) {
        // 1. Validate incoming event
        if (event == null
                || event.eventId() == null
                || event.eventId().isBlank()
                || event.paymentId() == null
                || event.paymentId().isBlank()
                || event.status() == null
                || event.sequenceNumber() < 1) {
            return false;
        }

        // 2. Get or create state for this payment
        PaymentState state = payments.computeIfAbsent(event.eventId(), (id -> new PaymentState()));

        // 3. Ignore already processed events
        if (event.sequenceNumber() <= state.lastSequence ){
            return false;
        }

        // 4. Buffer the event (ignore duplicate sequence)
        PaymentEvent paymentEvent = state.buffer.putIfAbsent(event.sequenceNumber(), event);
        if (paymentEvent != null){
            return false;
        }

        // 5. Process events in consecutive sequence order
        boolean changed = false;

        while (true){
            long nextSequence = state.lastSequence + 1;
            PaymentEvent nextEvent =
                    state.buffer.get(nextSequence);

            // Missing event: wait for it
            if (nextEvent == null) {
                break;
            }

            // Invalid transition: stop processing
            if (!isValidTransition(
                    state.status, nextEvent.status())) {
                break;
            }
            // Apply valid event
            state.status = nextEvent.status();
            state.lastSequence = nextSequence;

            // Remove successfully processed event
            state.buffer.remove(nextSequence);
            changed = true;
        }

        return changed;

    }

    private boolean isValidTransition(
            PaymentStatus currentStatus,
            PaymentStatus newStatus) {

        // A new payment must start with PENDING
        if (currentStatus == null) {
            return newStatus == PaymentStatus.PENDING;
        }

        return ALLOWED_TRANSITIONS
                .getOrDefault(currentStatus, Collections.emptySet())
                .contains(newStatus);
    }

    private static class PaymentState {
        PaymentStatus status;
        long lastSequence = 0;
        Map<Long, PaymentEvent> buffer = new HashMap<>();
    }
}
