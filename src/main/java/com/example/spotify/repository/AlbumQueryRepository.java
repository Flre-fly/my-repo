package com.example.spotify.repository;

import com.example.spotify.dto.AlbumCountResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
@RequiredArgsConstructor
public class AlbumQueryRepository {
    private final DatabaseClient client;

    public Flux<AlbumCountResponse> countByYear(int year, int page, int size) {
        return client.sql("""
                SELECT a.name AS artist,
                       al.release_year AS year,
                       COUNT(al.id) AS count
                FROM artist a
                JOIN album al ON al.artist_id = a.id
                WHERE al.release_year = :year
                GROUP BY a.name, al.release_year
                ORDER BY a.name
                LIMIT :size OFFSET :offset
        """)
                .bind("year", year)
                .bind("size", size)
                .bind("offset", page * size)
                .map(row -> new AlbumCountResponse(
                        row.get("artist", String.class),
                        row.get("year", Integer.class),
                        row.get("count", Long.class)
                ))
                .all();
    }
}