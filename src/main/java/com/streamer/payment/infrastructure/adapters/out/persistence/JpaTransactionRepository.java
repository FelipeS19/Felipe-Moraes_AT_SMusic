package com.streamer.payment.infrastructure.adapters.out.persistence;

import com.streamer.payment.infrastructure.adapters.out.persistence.entities.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface JpaTransactionRepository extends JpaRepository<TransactionEntity, UUID> {
    List<TransactionEntity> findByCreditCardIdAndTimestampAfter(UUID creditCardId, LocalDateTime timestamp);
}
