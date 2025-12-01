package com.example.spotify.domain;


import lombok.Builder;
import lombok.Getter;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Table("track")
@Getter
@Builder
public class Track {

    @Id
    private long id;

    private long albumId;

    private String title;
}