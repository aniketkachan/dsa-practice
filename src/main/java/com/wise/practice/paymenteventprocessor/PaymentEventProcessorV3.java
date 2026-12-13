package com.wise.practice.paymenteventprocessor;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class PaymentEventProcessorV3 {

    private final ConcurrentHashMap<String, PaymentState> payments =
            new ConcurrentHashMap<>();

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

        AtomicBoolean result = new AtomicBoolean(false);

        payments.compute(event.paymentId(), (String paymentId, PaymentState state ) -> {

            if (state == null){
                state = new PaymentState();
            }

            // 3. Ignore already processed events
            if (event.sequenceNumber() <= state.lastSequence ){
                return state;
            }
            // 4. Buffer the event (ignore duplicate sequence)
            PaymentEvent currentPaymentEvent = state.buffer.putIfAbsent(event.sequenceNumber(), event);
            if (currentPaymentEvent != null){
                return state;
            }
            // 5. Process events in consecutive sequence order
            while (true){
                long newSequence = state.lastSequence +1;
                PaymentEvent nextEvent = state.buffer.get(newSequence);
                if (nextEvent == null){
                    break;
                }
                // Invalid transition: stop processing
                if (!isValidTransition(state.status, nextEvent.status())){
                    break;
                }

                // Apply valid event
                state.status = nextEvent.status();
                state.lastSequence = newSequence;

                state.buffer.remove(newSequence);
                result.set(true);
            }
            return state;
        });
        return result.get();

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

    public PaymentStatus getStatus(String paymentId){
        if(paymentId == null){
            return null;
        }
        AtomicReference<PaymentStatus> result = new AtomicReference<>();
        payments.computeIfPresent(paymentId, (String id, PaymentState state) -> {
            result.set(state.status);
            return state;
        } );

        return result.get();
    }

}
