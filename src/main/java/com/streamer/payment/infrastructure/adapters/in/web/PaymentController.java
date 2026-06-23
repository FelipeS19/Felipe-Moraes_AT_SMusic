package com.streamer.payment.infrastructure.adapters.in.web;

import com.streamer.payment.application.ports.in.AuthorizeTransactionUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.UUID;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final AuthorizeTransactionUseCase authorizeTransactionUseCase;

    public PaymentController(AuthorizeTransactionUseCase authorizeTransactionUseCase) {
        this.authorizeTransactionUseCase = authorizeTransactionUseCase;
    }

    @PostMapping("/authorize")
    public ResponseEntity<TransactionResponse> authorize(@RequestBody TransactionRequest request) {
        try {
            AuthorizeTransactionUseCase.AuthorizeTransactionCommand command = AuthorizeTransactionUseCase.AuthorizeTransactionCommand.builder()
                    .creditCardId(request.getCreditCardId())
                    .amount(request.getAmount())
                    .merchant(request.getMerchant())
                    .build();

            UUID transactionId = authorizeTransactionUseCase.authorize(command);
            return ResponseEntity.ok(new TransactionResponse(transactionId, "AUTHORIZED"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(new TransactionResponse(null, "REJECTED: " + e.getMessage()));
        }
    }

    public static class TransactionRequest {
        private UUID creditCardId;
        private BigDecimal amount;
        private String merchant;

        public UUID getCreditCardId() { return creditCardId; }
        public void setCreditCardId(UUID creditCardId) { this.creditCardId = creditCardId; }
        public BigDecimal getAmount() { return amount; }
        public void setAmount(BigDecimal amount) { this.amount = amount; }
        public String getMerchant() { return merchant; }
        public void setMerchant(String merchant) { this.merchant = merchant; }
    }

    public static class TransactionResponse {
        private UUID transactionId;
        private String status;

        public TransactionResponse(UUID transactionId, String status) {
            this.transactionId = transactionId;
            this.status = status;
        }

        public UUID getTransactionId() { return transactionId; }
        public String getStatus() { return status; }
    }
}
