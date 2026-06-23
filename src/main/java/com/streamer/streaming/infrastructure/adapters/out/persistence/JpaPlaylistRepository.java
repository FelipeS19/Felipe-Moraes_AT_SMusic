package com.streamer.streaming.infrastructure.adapters.out.persistence;

import com.streamer.streaming.infrastructure.adapters.out.persistence.entities.PlaylistEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface JpaPlaylistRepository extends JpaRepository<PlaylistEntity, UUID> {
    Optional<PlaylistEntity> findByAccountIdAndIsFavoritesTrue(UUID accountId);
}
