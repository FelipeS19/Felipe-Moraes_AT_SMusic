package com.streamer.payment.infrastructure.adapters.out.persistence.entities;

import com.streamer.payment.domain.models.CreditCard;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.YearMonth;
import java.util.UUID;

@Entity
@Table(name = "credit_cards")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreditCardEntity {

    @Id
    private UUID id;
    private String number;
    private boolean active;
    private YearMonth expirationDate;

    public CreditCard toDomain() {
        return new CreditCard(id, number, active, expirationDate);
    }

    public static CreditCardEntity fromDomain(CreditCard creditCard) {
        return new CreditCardEntity(creditCard.getId(), creditCard.getNumber(), creditCard.isActive(), creditCard.getExpirationDate());
    }
}
