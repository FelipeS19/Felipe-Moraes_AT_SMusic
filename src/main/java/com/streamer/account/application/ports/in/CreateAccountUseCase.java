package com.streamer.account.application.ports.in;

import lombok.Builder;
import lombok.Data;

import java.util.UUID;

public interface CreateAccountUseCase {

    UUID createAccount(CreateAccountCommand command);

    @Data
    @Builder
    class CreateAccountCommand {
        private String name;
        private String email;
    }
}
