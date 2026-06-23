package com.streamer.streaming.application.ports.out;

import com.streamer.streaming.domain.models.Playlist;

import java.util.Optional;
import java.util.UUID;

public interface PlaylistRepository {
    Optional<Playlist> findById(UUID id);
    Playlist save(Playlist playlist);
    Optional<Playlist> findFavoritesByAccountId(UUID accountId);
}
