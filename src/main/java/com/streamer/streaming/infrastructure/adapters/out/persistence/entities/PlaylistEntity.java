package com.streamer.streaming.infrastructure.adapters.out.persistence.entities;

import com.streamer.streaming.domain.models.Playlist;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Entity
@Table(name = "playlists")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlaylistEntity {

    @Id
    private UUID id;
    private UUID accountId;
    private String name;
    private boolean isFavorites;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "playlist_songs",
            joinColumns = @JoinColumn(name = "playlist_id"),
            inverseJoinColumns = @JoinColumn(name = "song_id")
    )
    private List<SongEntity> songs = new ArrayList<>();

    public Playlist toDomain() {
        return new Playlist(
                id,
                accountId,
                name,
                isFavorites,
                songs.stream().map(SongEntity::toDomain).collect(Collectors.toList())
        );
    }

    public static PlaylistEntity fromDomain(Playlist playlist) {
        return new PlaylistEntity(
                playlist.getId(),
                playlist.getAccountId(),
                playlist.getName(),
                playlist.isFavorites(),
                playlist.getSongs().stream().map(SongEntity::fromDomain).collect(Collectors.toList())
        );
    }
}
