package com.streamer.streaming.infrastructure.adapters.out.persistence;

import com.streamer.streaming.infrastructure.adapters.out.persistence.entities.SongEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JpaSongRepository extends JpaRepository<SongEntity, UUID> {
}
