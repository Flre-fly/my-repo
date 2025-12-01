package com.example.spotify.repository;

import com.example.spotify.domain.Artist;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

/**
 * Artist 엔티티용 리액티브 리포지토리.
 * 설계 의도:
 * - 이름으로 단건 조회를 제공하고, findOrCreate 헬퍼로 간편한 upsert 유사 동작을 제공합니다.
 */
public interface ArtistRepository extends R2dbcRepository<Artist, Long> {

    Mono<Artist> findByName(String name);

    default Mono<Artist> findOrCreate(String name) {
        return findByName(name)
                .switchIfEmpty(
                        save(Artist.builder().name(name).build())
                );
    }
}