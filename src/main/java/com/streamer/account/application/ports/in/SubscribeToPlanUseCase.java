package com.streamer.account.application.ports.in;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

public interface SubscribeToPlanUseCase {

    void subscribe(SubscribeCommand command);

    @Data
    @Builder
    class SubscribeCommand {
        private UUID accountId;
        private UUID planId;
        private UUID creditCardId;
    }
}
