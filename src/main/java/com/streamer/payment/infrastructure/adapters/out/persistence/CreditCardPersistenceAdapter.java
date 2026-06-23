package com.streamer.payment.infrastructure.adapters.out.persistence;

import com.streamer.payment.application.ports.out.CreditCardRepository;
import com.streamer.payment.domain.models.CreditCard;
import com.streamer.payment.infrastructure.adapters.out.persistence.entities.CreditCardEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@SuppressWarnings("null")
public class CreditCardPersistenceAdapter implements CreditCardRepository {

    private final JpaCreditCardRepository jpaRepository;

    public CreditCardPersistenceAdapter(JpaCreditCardRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<CreditCard> findById(UUID id) {
        return jpaRepository.findById(id).map(CreditCardEntity::toDomain);
    }

    @Override
    public CreditCard save(CreditCard creditCard) {
        CreditCardEntity entity = CreditCardEntity.fromDomain(creditCard);
        return jpaRepository.save(entity).toDomain();
    }
}
