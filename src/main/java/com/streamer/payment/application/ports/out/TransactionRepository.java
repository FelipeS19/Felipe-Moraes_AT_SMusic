package com.streamer.payment.application.ports.out;

import com.streamer.payment.domain.models.Transaction;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

public interface TransactionRepository {
    Transaction save(Transaction transaction);
    List<Transaction> findTransactionsByCreditCardAndTimestampAfter(UUID creditCardId, LocalDateTime timestamp);
}
