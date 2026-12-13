package com.wise.practice.retry;

public class RetryableException extends Exception {
    public RetryableException(String message) {
        super(message);
    }
}