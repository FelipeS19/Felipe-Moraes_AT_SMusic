package com.streamer.account.domain.models;

import com.streamer.account.domain.exceptions.ActivePlanAlreadyExistsException;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

class AccountTest {

    @Test
    void shouldAddSubscriptionWhenNoActivePlan() {
        Account account = new Account();
        account.setId(UUID.randomUUID());

        Subscription sub = Subscription.builder()
                .id(UUID.randomUUID())
                .active(true)
                .startDate(LocalDateTime.now())
                .build();

        assertDoesNotThrow(() -> account.addSubscription(sub));
    }

    @Test
    void shouldThrowExceptionWhenActivePlanAlreadyExists() {
        Account account = new Account();
        account.setId(UUID.randomUUID());

        Subscription sub1 = Subscription.builder()
                .id(UUID.randomUUID())
                .active(true)
                .startDate(LocalDateTime.now())
                .build();
        account.addSubscription(sub1);

        Subscription sub2 = Subscription.builder()
                .id(UUID.randomUUID())
                .active(true)
                .startDate(LocalDateTime.now())
                .build();

        assertThrows(ActivePlanAlreadyExistsException.class, () -> account.addSubscription(sub2));
    }
}
