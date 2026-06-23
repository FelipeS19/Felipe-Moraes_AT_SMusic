package com.streamer.payment.application.ports.out;

import com.streamer.payment.domain.models.CreditCard;

import java.util.Optional;
import java.util.UUID;

public interface CreditCardRepository {
    Optional<CreditCard> findById(UUID id);
    CreditCard save(CreditCard creditCard);
}
