package com.streamer.streaming.application.services;

import com.streamer.streaming.application.ports.in.ManagePlaylistUseCase;
import com.streamer.streaming.application.ports.out.PlaylistRepository;
import com.streamer.streaming.application.ports.out.SongRepository;
import com.streamer.streaming.domain.models.Playlist;
import com.streamer.streaming.domain.models.Song;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PlaylistService implements ManagePlaylistUseCase {

    private final PlaylistRepository playlistRepository;
    private final SongRepository songRepository;

    public PlaylistService(PlaylistRepository playlistRepository, SongRepository songRepository) {
        this.playlistRepository = playlistRepository;
        this.songRepository = songRepository;
    }

    @Override
    public UUID createPlaylist(UUID accountId, String name) {
        Playlist playlist = Playlist.builder()
                .id(UUID.randomUUID())
                .accountId(accountId)
                .name(name)
                .isFavorites(false)
                .build();
        return playlistRepository.save(playlist).getId();
    }

    @Override
    public void addSongToPlaylist(UUID playlistId, UUID songId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new IllegalArgumentException("Playlist not found"));
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new IllegalArgumentException("Song not found"));

        playlist.addSong(song);
        playlistRepository.save(playlist);
    }

    @Override
    public void favoriteSong(UUID accountId, UUID songId) {
        Playlist favoritesPlaylist = playlistRepository.findFavoritesByAccountId(accountId)
                .orElseGet(() -> {
                    Playlist newFav = Playlist.builder()
                            .id(UUID.randomUUID())
                            .accountId(accountId)
                            .name("Favorites")
                            .isFavorites(true)
                            .build();
                    return playlistRepository.save(newFav);
                });

        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new IllegalArgumentException("Song not found"));

        favoritesPlaylist.addSong(song);
        playlistRepository.save(favoritesPlaylist);
    }
}
