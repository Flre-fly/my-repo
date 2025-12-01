package com.example.spotify.repository;


import com.example.spotify.domain.Track;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface TrackRepository extends R2dbcRepository<Track, Long> {
    @Query("SELECT * FROM track WHERE album_id = :albumId AND title = :title")
    Mono<Track> findByAlbumIdAndTitle(Long albumId, String title);
}