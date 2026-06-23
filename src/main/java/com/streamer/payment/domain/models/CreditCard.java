package com.streamer.payment.domain.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.YearMonth;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreditCard {
    private UUID id;
    private String number;
    private boolean active;
    private YearMonth expirationDate;

    public boolean isValid() {
        if (!active) return false;
        if (expirationDate == null || expirationDate.isBefore(YearMonth.now())) {
            return false;
        }
        return true;
    }
}
