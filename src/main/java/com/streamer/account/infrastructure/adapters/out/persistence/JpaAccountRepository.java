package com.streamer.account.infrastructure.adapters.out.persistence;

import com.streamer.account.infrastructure.adapters.out.persistence.entities.AccountEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaAccountRepository extends JpaRepository<AccountEntity, UUID> {
}
