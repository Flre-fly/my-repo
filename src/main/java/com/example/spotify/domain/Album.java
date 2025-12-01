package com.example.spotify.domain;

import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * 앨범 도메인 엔티티.
 * 설계 의도:
 * - Artist(1) : Album(N) 관계를 반영합니다.
 * - releaseYear는 질의 최적화를 위해 정수로 보관합니다.
 */
@Table("album")
@Getter
@Builder
public class Album {
    @Id
    private long id;

    private long artistId;

    private String title;

    private Integer releaseYear;
}