package com.streamer.account.domain.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Subscription {
    private UUID id;
    private Plan plan;
    private LocalDateTime startDate;
    private boolean active;

    public void cancel() {
        this.active = false;
    }
}
