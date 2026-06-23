package com.streamer.payment.domain.services;

import com.streamer.payment.domain.exceptions.CardNotActiveException;
import com.streamer.payment.domain.exceptions.DuplicatedTransactionException;
import com.streamer.payment.domain.exceptions.HighFrequencyTransactionException;
import com.streamer.payment.domain.models.CreditCard;
import com.streamer.payment.domain.models.Transaction;


import java.util.List;

public class TransactionAuthorizationService {

    public void validate(Transaction transaction, CreditCard creditCard, List<Transaction> recentTransactions) {
        if (!creditCard.isValid()) {
            throw new CardNotActiveException("O cartão de crédito não está ativo ou é inválido.");
        }

        if (recentTransactions != null) {
            if (recentTransactions.size() >= 3) {
                throw new HighFrequencyTransactionException("Não deve haver mais de 3 transações em um intervalo de 2 minutos.");
            }

            long duplicatedCount = recentTransactions.stream()
                    .filter(t -> t.getMerchant().equals(transaction.getMerchant()) && t.getAmount().compareTo(transaction.getAmount()) == 0)
                    .count();

            if (duplicatedCount >= 2) {
                throw new DuplicatedTransactionException("Não deve haver mais de 2 transações semelhantes em um intervalo de 2 minutos.");
            }
        }
    }
}
