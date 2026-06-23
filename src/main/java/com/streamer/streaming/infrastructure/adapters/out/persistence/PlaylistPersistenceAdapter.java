package com.streamer.streaming.infrastructure.adapters.out.persistence;

import com.streamer.streaming.application.ports.out.PlaylistRepository;
import com.streamer.streaming.domain.models.Playlist;
import com.streamer.streaming.infrastructure.adapters.out.persistence.entities.PlaylistEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@SuppressWarnings("null")
public class PlaylistPersistenceAdapter implements PlaylistRepository {

    private final JpaPlaylistRepository jpaRepository;

    public PlaylistPersistenceAdapter(JpaPlaylistRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Playlist> findById(UUID id) {
        return jpaRepository.findById(id).map(PlaylistEntity::toDomain);
    }

    @Override
    public Playlist save(Playlist playlist) {
        PlaylistEntity entity = PlaylistEntity.fromDomain(playlist);
        return jpaRepository.save(entity).toDomain();
    }

    @Override
    public Optional<Playlist> findFavoritesByAccountId(UUID accountId) {
        return jpaRepository.findByAccountIdAndIsFavoritesTrue(accountId).map(PlaylistEntity::toDomain);
    }
}
