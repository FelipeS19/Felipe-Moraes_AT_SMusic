package com.streamer.payment.infrastructure.adapters.out.persistence.entities;

import com.streamer.payment.domain.models.Transaction;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "transactions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TransactionEntity {

    @Id
    private UUID id;

    private UUID creditCardId;
    
    private BigDecimal amount;
    
    private String merchant;
    
    private LocalDateTime timestamp;

    @Enumerated(EnumType.STRING)
    private Transaction.TransactionStatus status;

    public Transaction toDomain() {
        return new Transaction(id, creditCardId, amount, merchant, timestamp, status);
    }

    public static TransactionEntity fromDomain(Transaction transaction) {
        return new TransactionEntity(transaction.getId(), transaction.getCreditCardId(), transaction.getAmount(), transaction.getMerchant(), transaction.getTimestamp(), transaction.getStatus());
    }
}
