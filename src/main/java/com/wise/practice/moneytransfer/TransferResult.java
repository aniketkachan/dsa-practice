package com.wise.practice.moneytransfer;

public record TransferResult(String transferId,
                             String status,
                             String message) {
}
