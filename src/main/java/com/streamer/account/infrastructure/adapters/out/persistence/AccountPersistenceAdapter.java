package com.streamer.account.infrastructure.adapters.out.persistence;

import com.streamer.account.application.ports.out.AccountRepository;
import com.streamer.account.domain.models.Account;
import com.streamer.account.infrastructure.adapters.out.persistence.entities.AccountEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@SuppressWarnings("null")
public class AccountPersistenceAdapter implements AccountRepository {

    private final JpaAccountRepository jpaRepository;

    public AccountPersistenceAdapter(JpaAccountRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Account> findById(UUID id) {
        return jpaRepository.findById(id).map(AccountEntity::toDomain);
    }

    @Override
    public Account save(Account account) {
        AccountEntity entity = AccountEntity.fromDomain(account);
        return jpaRepository.save(entity).toDomain();
    }
}
