package com.streamer.payment.domain.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    private UUID id;
    private UUID creditCardId;
    private BigDecimal amount;
    private String merchant;
    private LocalDateTime timestamp;
    private TransactionStatus status;

    public enum TransactionStatus {
        AUTHORIZED, REJECTED
    }
}
