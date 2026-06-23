package com.streamer.payment.infrastructure.adapters.out.persistence;

import com.streamer.payment.infrastructure.adapters.out.persistence.entities.CreditCardEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaCreditCardRepository extends JpaRepository<CreditCardEntity, UUID> {
}
