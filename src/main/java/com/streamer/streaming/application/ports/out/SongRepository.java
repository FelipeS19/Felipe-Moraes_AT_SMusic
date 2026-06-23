package com.streamer.streaming.application.ports.out;

import com.streamer.streaming.domain.models.Song;

import java.util.Optional;
import java.util.UUID;

public interface SongRepository {
    Optional<Song> findById(UUID id);
}
