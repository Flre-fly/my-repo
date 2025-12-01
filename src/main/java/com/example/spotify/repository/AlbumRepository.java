package com.example.spotify.repository;

import com.example.spotify.domain.Album;
import org.springframework.data.r2dbc.repository.R2dbcRepository;
import reactor.core.publisher.Mono;

/**
 * Album 엔티티용 리액티브 리포지토리.
 * 설계 의도:
 * - 동일 아티스트와 타이틀의 중복 생성을 방지하기 위해 findOrCreate 헬퍼를 제공합니다.
 */
public interface AlbumRepository extends R2dbcRepository<Album, Long> {

    Mono<Album> findByArtistIdAndTitle(Long artistId, String title);

    default Mono<Album> findOrCreate(Long artistId, String title, Integer releaseYear) {
        return findByArtistIdAndTitle(artistId, title)
                .switchIfEmpty(
                        save(Album.builder()
                                .artistId(artistId)
                                .title(title)
                                .releaseYear(releaseYear)
                                .build())
                );
    }
}