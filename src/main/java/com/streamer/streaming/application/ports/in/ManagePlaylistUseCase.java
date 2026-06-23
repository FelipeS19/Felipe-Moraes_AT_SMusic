package com.streamer.streaming.application.ports.in;

import java.util.UUID;

public interface ManagePlaylistUseCase {

    UUID createPlaylist(UUID accountId, String name);
    void addSongToPlaylist(UUID playlistId, UUID songId);
    void favoriteSong(UUID accountId, UUID songId);
}
