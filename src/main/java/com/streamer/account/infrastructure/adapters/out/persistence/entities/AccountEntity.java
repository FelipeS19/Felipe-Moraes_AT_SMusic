package com.streamer.account.infrastructure.adapters.out.persistence.entities;

import com.streamer.account.domain.models.Account;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Entity
@Table(name = "accounts")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountEntity {

    @Id
    private UUID id;
    private String name;
    private String email;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    @JoinColumn(name = "account_id")
    private List<SubscriptionEntity> subscriptions = new ArrayList<>();

    public Account toDomain() {
        return new Account(
                id,
                name,
                email,
                subscriptions.stream().map(SubscriptionEntity::toDomain).collect(Collectors.toList())
        );
    }

    public static AccountEntity fromDomain(Account account) {
        return new AccountEntity(
                account.getId(),
                account.getName(),
                account.getEmail(),
                account.getSubscriptions().stream().map(SubscriptionEntity::fromDomain).collect(Collectors.toList())
        );
    }
}
