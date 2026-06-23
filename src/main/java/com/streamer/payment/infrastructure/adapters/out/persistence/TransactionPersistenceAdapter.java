package com.streamer.payment.infrastructure.adapters.out.persistence;

import com.streamer.payment.application.ports.out.TransactionRepository;
import com.streamer.payment.domain.models.Transaction;
import com.streamer.payment.infrastructure.adapters.out.persistence.entities.TransactionEntity;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Component
@SuppressWarnings("null")
public class TransactionPersistenceAdapter implements TransactionRepository {

    private final JpaTransactionRepository jpaRepository;

    public TransactionPersistenceAdapter(JpaTransactionRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Transaction save(Transaction transaction) {
        TransactionEntity entity = TransactionEntity.fromDomain(transaction);
        return jpaRepository.save(entity).toDomain();
    }

    @Override
    public List<Transaction> findTransactionsByCreditCardAndTimestampAfter(UUID creditCardId, LocalDateTime timestamp) {
        return jpaRepository.findByCreditCardIdAndTimestampAfter(creditCardId, timestamp)
                .stream()
                .map(TransactionEntity::toDomain)
                .collect(Collectors.toList());
    }
}
