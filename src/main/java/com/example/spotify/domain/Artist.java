package com.example.spotify.domain;

import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * 아티스트 도메인 엔티티.
 * 설계 의도:
 * - 단순히 이름만 보유하여 참조 무결성과 조회의 기준으로 사용합니다.
 */
@Table("artist")
@Getter
@Builder
public class Artist {

    @Id
    private long id;

    private String name;
}