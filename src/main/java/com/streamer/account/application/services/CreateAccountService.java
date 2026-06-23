package com.streamer.account.application.services;

import com.streamer.account.application.ports.in.CreateAccountUseCase;
import com.streamer.account.application.ports.out.AccountRepository;
import com.streamer.account.domain.models.Account;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CreateAccountService implements CreateAccountUseCase {

    private final AccountRepository accountRepository;

    public CreateAccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public UUID createAccount(CreateAccountCommand command) {
        Account newAccount = Account.builder()
                .id(UUID.randomUUID())
                .name(command.getName())
                .email(command.getEmail())
                .build();

        return accountRepository.save(newAccount).getId();
    }
}
