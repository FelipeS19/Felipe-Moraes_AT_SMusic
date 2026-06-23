package com.streamer.payment.application.ports.in;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

public interface AuthorizeTransactionUseCase {
    UUID authorize(AuthorizeTransactionCommand command);

    @Data
    @Builder
    class AuthorizeTransactionCommand {
        private UUID creditCardId;
        private BigDecimal amount;
        private String merchant;
    }
}
