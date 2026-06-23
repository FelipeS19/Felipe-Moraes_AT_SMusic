package com.streamer.streaming.infrastructure.adapters.in.web;

import com.streamer.streaming.application.ports.in.ManagePlaylistUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    private final ManagePlaylistUseCase managePlaylistUseCase;

    public PlaylistController(ManagePlaylistUseCase managePlaylistUseCase) {
        this.managePlaylistUseCase = managePlaylistUseCase;
    }

    @PostMapping
    public ResponseEntity<UUID> createPlaylist(@RequestBody CreatePlaylistRequest request) {
        try {
            UUID playlistId = managePlaylistUseCase.createPlaylist(request.getAccountId(), request.getName());
            return ResponseEntity.ok(playlistId);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("/{playlistId}/songs/{songId}")
    public ResponseEntity<String> addSongToPlaylist(@PathVariable UUID playlistId, @PathVariable UUID songId) {
        try {
            managePlaylistUseCase.addSongToPlaylist(playlistId, songId);
            return ResponseEntity.ok("Música adicionada à playlist.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/favorites")
    public ResponseEntity<String> favoriteSong(@RequestBody FavoriteSongRequest request) {
        try {
            managePlaylistUseCase.favoriteSong(request.getAccountId(), request.getSongId());
            return ResponseEntity.ok("Música adicionada aos favoritos.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    public static class CreatePlaylistRequest {
        private UUID accountId;
        private String name;

        public UUID getAccountId() { return accountId; }
        public void setAccountId(UUID accountId) { this.accountId = accountId; }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
    }

    public static class FavoriteSongRequest {
        private UUID accountId;
        private UUID songId;

        public UUID getAccountId() { return accountId; }
        public void setAccountId(UUID accountId) { this.accountId = accountId; }
        public UUID getSongId() { return songId; }
        public void setSongId(UUID songId) { this.songId = songId; }
    }
}
