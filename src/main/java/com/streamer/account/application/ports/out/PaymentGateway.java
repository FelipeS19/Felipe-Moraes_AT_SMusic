package com.streamer.account.application.ports.out;

import java.math.BigDecimal;
import java.util.UUID;

public interface PaymentGateway {
    UUID authorizePayment(UUID creditCardId, BigDecimal amount, String merchant);
}
