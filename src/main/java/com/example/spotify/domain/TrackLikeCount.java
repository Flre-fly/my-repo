package com.example.spotify.domain;

import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("track_like_count")
@Getter
@Builder
public class TrackLikeCount {

    @Id
    private Long trackId;

    private Long likeCount;
}