package com.streamer.account.application.ports.out;

import com.streamer.account.domain.models.Plan;

import java.util.Optional;
import java.util.UUID;

public interface PlanRepository {
    Optional<Plan> findById(UUID id);
}
