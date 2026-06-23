package com.streamer.payment.infrastructure.config;

import com.streamer.payment.domain.services.TransactionAuthorizationService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PaymentConfig {

    @Bean
    public TransactionAuthorizationService transactionAuthorizationService() {
        return new TransactionAuthorizationService();
    }
}
