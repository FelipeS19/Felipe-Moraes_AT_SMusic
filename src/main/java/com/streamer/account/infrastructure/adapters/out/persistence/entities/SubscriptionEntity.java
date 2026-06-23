package com.streamer.account.infrastructure.adapters.out.persistence.entities;

import com.streamer.account.domain.models.Subscription;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "subscriptions")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SubscriptionEntity {

    @Id
    private UUID id;

    @ManyToOne
    private PlanEntity plan;

    private LocalDateTime startDate;
    private boolean active;

    public Subscription toDomain() {
        return new Subscription(id, plan.toDomain(), startDate, active);
    }

    public static SubscriptionEntity fromDomain(Subscription subscription) {
        return new SubscriptionEntity(subscription.getId(), PlanEntity.fromDomain(subscription.getPlan()), subscription.getStartDate(), subscription.isActive());
    }
}
