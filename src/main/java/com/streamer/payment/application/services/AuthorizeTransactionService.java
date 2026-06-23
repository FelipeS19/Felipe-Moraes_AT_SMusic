package com.streamer.payment.application.services;

import com.streamer.payment.application.ports.in.AuthorizeTransactionUseCase;
import com.streamer.payment.application.ports.out.CreditCardRepository;
import com.streamer.payment.application.ports.out.TransactionRepository;
import com.streamer.payment.domain.models.CreditCard;
import com.streamer.payment.domain.models.Transaction;
import com.streamer.payment.domain.services.TransactionAuthorizationService;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class AuthorizeTransactionService implements AuthorizeTransactionUseCase {

    private final TransactionRepository transactionRepository;
    private final CreditCardRepository creditCardRepository;
    private final TransactionAuthorizationService authorizationService;

    public AuthorizeTransactionService(TransactionRepository transactionRepository, CreditCardRepository creditCardRepository, TransactionAuthorizationService authorizationService) {
        this.transactionRepository = transactionRepository;
        this.creditCardRepository = creditCardRepository;
        this.authorizationService = authorizationService;
    }

    @Override
    public UUID authorize(AuthorizeTransactionCommand command) {
        CreditCard creditCard = creditCardRepository.findById(command.getCreditCardId())
                .orElseThrow(() -> new IllegalArgumentException("Credit card not found"));

        LocalDateTime twoMinutesAgo = LocalDateTime.now().minusMinutes(2);
        List<Transaction> recentTransactions = transactionRepository.findTransactionsByCreditCardAndTimestampAfter(creditCard.getId(), twoMinutesAgo);

        Transaction transaction = Transaction.builder()
                .id(UUID.randomUUID())
                .creditCardId(creditCard.getId())
                .amount(command.getAmount())
                .merchant(command.getMerchant())
                .timestamp(LocalDateTime.now())
                .status(Transaction.TransactionStatus.AUTHORIZED)
                .build();

        try {
            authorizationService.validate(transaction, creditCard, recentTransactions);
        } catch (Exception e) {
            transaction.setStatus(Transaction.TransactionStatus.REJECTED);
            transactionRepository.save(transaction);
            throw e; // Rethrow to notify the caller about the specific rejection reason
        }

        Transaction savedTransaction = transactionRepository.save(transaction);
        return savedTransaction.getId();
    }
}
