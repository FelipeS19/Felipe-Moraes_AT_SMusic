package com.streamer.account.infrastructure.adapters.out.persistence;

import com.streamer.account.infrastructure.adapters.out.persistence.entities.PlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaPlanRepository extends JpaRepository<PlanEntity, UUID> {
}
