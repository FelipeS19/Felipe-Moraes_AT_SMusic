package com.streamer.payment.domain.exceptions;

public class HighFrequencyTransactionException extends RuntimeException {
    public HighFrequencyTransactionException(String message) {
        super(message);
    }
}
