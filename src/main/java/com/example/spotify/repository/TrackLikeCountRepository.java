package com.example.spotify.repository;


import com.example.spotify.domain.TrackLikeCount;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

public interface TrackLikeCountRepository extends R2dbcRepository<TrackLikeCount, Long> {

    @Query("""
        INSERT INTO track_like_count (track_id, like_count)
        VALUES (:trackId, 1)
        ON CONFLICT (track_id)
        DO UPDATE SET like_count = track_like_count.like_count + 1
        RETURNING like_count
    """)
    Mono<Long> upsertAndIncrement(Long trackId);
}