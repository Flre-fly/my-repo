package com.example.spotify.repository;

import com.example.spotify.domain.LikeHistory;
import com.example.spotify.dto.TopLikeResponse;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Flux;

public interface LikeHistoryRepository extends R2dbcRepository<LikeHistory, Long> {

    /**
     * 최근 1시간 동안 가장 많이 좋아요를 받은 상위 10개 트랙을 조회합니다.
     */
    @Query("""
        SELECT track_id AS trackId, COUNT(*) as cnt
        FROM like_history
        WHERE created_at >= NOW() - INTERVAL '1 hour'
        GROUP BY track_id
        ORDER BY cnt DESC
        LIMIT :limit
    """)
    Flux<TopLikeResponse> findTop10ByLastHour(int limit);
}