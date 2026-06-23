package com.streamer.payment.domain.exceptions;

public class DuplicatedTransactionException extends RuntimeException {
    public DuplicatedTransactionException(String message) {
        super(message);
    }
}
