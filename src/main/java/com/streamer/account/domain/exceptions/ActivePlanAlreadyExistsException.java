package com.streamer.account.domain.exceptions;

public class ActivePlanAlreadyExistsException extends RuntimeException {
    public ActivePlanAlreadyExistsException(String message) {
        super(message);
    }
}
