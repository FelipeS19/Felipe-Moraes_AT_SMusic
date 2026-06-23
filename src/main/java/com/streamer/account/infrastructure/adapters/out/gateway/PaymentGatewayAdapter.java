package com.streamer.account.infrastructure.adapters.out.gateway;

import com.streamer.account.application.ports.out.PaymentGateway;
import com.streamer.payment.application.ports.in.AuthorizeTransactionUseCase;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.UUID;

@Component
public class PaymentGatewayAdapter implements PaymentGateway {

    private final AuthorizeTransactionUseCase authorizeTransactionUseCase;

    public PaymentGatewayAdapter(AuthorizeTransactionUseCase authorizeTransactionUseCase) {
        this.authorizeTransactionUseCase = authorizeTransactionUseCase;
    }

    @Override
    public UUID authorizePayment(UUID creditCardId, BigDecimal amount, String merchant) {
        AuthorizeTransactionUseCase.AuthorizeTransactionCommand command = AuthorizeTransactionUseCase.AuthorizeTransactionCommand.builder()
                .creditCardId(creditCardId)
                .amount(amount)
                .merchant(merchant)
                .build();
        return authorizeTransactionUseCase.authorize(command);
    }
}
