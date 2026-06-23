package com.streamer.account.infrastructure.adapters.out.persistence.entities;

import com.streamer.account.domain.models.Plan;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "plans")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlanEntity {

    @Id
    private UUID id;
    private String name;
    private BigDecimal price;

    public Plan toDomain() {
        return new Plan(id, name, price);
    }

    public static PlanEntity fromDomain(Plan plan) {
        return new PlanEntity(plan.getId(), plan.getName(), plan.getPrice());
    }
}
