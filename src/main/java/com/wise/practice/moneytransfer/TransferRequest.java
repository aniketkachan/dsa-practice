package com.wise.practice.moneytransfer;

import java.math.BigDecimal;

public record TransferRequest(
        String idempotencyKey,
        String fromAccountId,
        String toAccountId,
        BigDecimal amount) {
}
