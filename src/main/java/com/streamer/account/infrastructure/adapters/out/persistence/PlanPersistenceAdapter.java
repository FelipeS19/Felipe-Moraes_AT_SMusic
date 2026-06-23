package com.streamer.account.infrastructure.adapters.out.persistence;

import com.streamer.account.application.ports.out.PlanRepository;
import com.streamer.account.domain.models.Plan;
import com.streamer.account.infrastructure.adapters.out.persistence.entities.PlanEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@SuppressWarnings("null")
public class PlanPersistenceAdapter implements PlanRepository {

    private final JpaPlanRepository jpaRepository;

    public PlanPersistenceAdapter(JpaPlanRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Plan> findById(UUID id) {
        return jpaRepository.findById(id).map(PlanEntity::toDomain);
    }
}
