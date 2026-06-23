package com.streamer.account.application.ports.out;

import com.streamer.account.domain.models.Account;

import java.util.Optional;
import java.util.UUID;

public interface AccountRepository {
    Optional<Account> findById(UUID id);
    Account save(Account account);
}
