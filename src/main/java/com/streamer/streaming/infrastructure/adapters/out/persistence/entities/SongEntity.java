package com.streamer.streaming.infrastructure.adapters.out.persistence.entities;

import com.streamer.streaming.domain.models.Song;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Entity
@Table(name = "songs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SongEntity {

    @Id
    private UUID id;
    private String title;
    private String artist;
    private int durationInSeconds;

    public Song toDomain() {
        return new Song(id, title, artist, durationInSeconds);
    }

    public static SongEntity fromDomain(Song song) {
        return new SongEntity(song.getId(), song.getTitle(), song.getArtist(), song.getDurationInSeconds());
    }
}
