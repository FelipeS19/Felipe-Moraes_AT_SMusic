package com.streamer.streaming.domain.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Song {
    private UUID id;
    private String title;
    private String artist;
    private int durationInSeconds;
}
