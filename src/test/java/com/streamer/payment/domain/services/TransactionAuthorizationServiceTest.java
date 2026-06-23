package com.streamer.payment.domain.services;

import com.streamer.payment.domain.exceptions.CardNotActiveException;
import com.streamer.payment.domain.exceptions.DuplicatedTransactionException;
import com.streamer.payment.domain.exceptions.HighFrequencyTransactionException;
import com.streamer.payment.domain.models.CreditCard;
import com.streamer.payment.domain.models.Transaction;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TransactionAuthorizationServiceTest {

    private TransactionAuthorizationService service;

    @BeforeEach
    void setUp() {
        service = new TransactionAuthorizationService();
    }

    @Test
    void shouldAuthorizeValidTransaction() {
        CreditCard card = new CreditCard(UUID.randomUUID(), "1234", true, YearMonth.now().plusYears(1));
        Transaction tx = new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.TEN, "Spotify", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED);

        assertDoesNotThrow(() -> service.validate(tx, card, new ArrayList<>()));
    }

    @Test
    void shouldRejectWhenCardNotActive() {
        CreditCard card = new CreditCard(UUID.randomUUID(), "1234", false, YearMonth.now().plusYears(1));
        Transaction tx = new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.TEN, "Spotify", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED);

        assertThrows(CardNotActiveException.class, () -> service.validate(tx, card, new ArrayList<>()));
    }

    @Test
    void shouldRejectWhenCardExpired() {
        CreditCard card = new CreditCard(UUID.randomUUID(), "1234", true, YearMonth.now().minusMonths(1));
        Transaction tx = new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.TEN, "Spotify", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED);

        assertThrows(CardNotActiveException.class, () -> service.validate(tx, card, new ArrayList<>()));
    }

    @Test
    void shouldRejectHighFrequencyTransactions() {
        CreditCard card = new CreditCard(UUID.randomUUID(), "1234", true, YearMonth.now().plusYears(1));
        Transaction tx = new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.TEN, "Spotify", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED);

        List<Transaction> recentTx = List.of(
                new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.ONE, "A", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED),
                new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.ONE, "B", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED),
                new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.ONE, "C", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED)
        );

        assertThrows(HighFrequencyTransactionException.class, () -> service.validate(tx, card, recentTx));
    }

    @Test
    void shouldRejectDuplicatedTransactions() {
        CreditCard card = new CreditCard(UUID.randomUUID(), "1234", true, YearMonth.now().plusYears(1));
        Transaction tx = new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.TEN, "Spotify", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED);

        List<Transaction> recentTx = List.of(
                new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.TEN, "Spotify", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED),
                new Transaction(UUID.randomUUID(), card.getId(), BigDecimal.TEN, "Spotify", LocalDateTime.now(), Transaction.TransactionStatus.AUTHORIZED)
        );

        assertThrows(DuplicatedTransactionException.class, () -> service.validate(tx, card, recentTx));
    }
}
