package com.streamer.streaming.infrastructure.adapters.out.persistence;

import com.streamer.streaming.application.ports.out.SongRepository;
import com.streamer.streaming.domain.models.Song;
import com.streamer.streaming.infrastructure.adapters.out.persistence.entities.SongEntity;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component
@SuppressWarnings("null")
public class SongPersistenceAdapter implements SongRepository {

    private final JpaSongRepository jpaRepository;

    public SongPersistenceAdapter(JpaSongRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Optional<Song> findById(UUID id) {
        return jpaRepository.findById(id).map(SongEntity::toDomain);
    }
}
