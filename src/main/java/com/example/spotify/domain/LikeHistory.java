package com.example.spotify.domain;


import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Table("like_history")
@Builder
@Getter
public class LikeHistory {

    @Id
    private long id;

    @Column("track_id")
    private long trackId;

    @Column("created_at")
    @CreatedDate
    private LocalDateTime createdAt;
}