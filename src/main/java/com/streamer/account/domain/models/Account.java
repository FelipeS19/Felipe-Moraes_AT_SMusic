package com.streamer.account.domain.models;

import com.streamer.account.domain.exceptions.ActivePlanAlreadyExistsException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Account {
    private UUID id;
    private String name;
    private String email;
    @Builder.Default
    private List<Subscription> subscriptions = new ArrayList<>();

    public void addSubscription(Subscription subscription) {
        if (subscription.isActive() && hasActiveSubscription()) {
            throw new ActivePlanAlreadyExistsException("O usuário pode ter somente um plano ativo.");
        }
        this.subscriptions.add(subscription);
    }

    public boolean hasActiveSubscription() {
        return subscriptions.stream().anyMatch(Subscription::isActive);
    }
}
