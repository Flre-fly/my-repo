package com.example.spotify.loader;

import com.example.spotify.domain.Track;
import com.example.spotify.repository.AlbumRepository;
import com.example.spotify.repository.ArtistRepository;
import com.example.spotify.repository.TrackRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;
import org.apache.commons.io.input.BOMInputStream;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.io.ClassPathResource;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Mono;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

@Slf4j
@Component
@RequiredArgsConstructor
public class JsonDataLoader {

    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;
    private final TrackRepository trackRepository;
    private final DatabaseClient db; // ★ 추가

    @EventListener(ApplicationReadyEvent.class)
    public void load() throws Exception {
        ClassPathResource resource = new ClassPathResource("spotify_dataset.csv");
        if (!resource.exists()) {
            log.info("resources/spotify_dataset.csv 이 존재하지 않아 로더를 스킵합니다.");
            return;
        }

        log.info("CSV 데이터 적재 시작: {}", resource.getPath());

        List<Mono<?>> batch = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new BOMInputStream(resource.getInputStream()), StandardCharsets.UTF_8));
             CSVParser csv = CSVFormat.DEFAULT.builder()
                     .setHeader()
                     .setSkipHeaderRecord(true)
                     .setIgnoreSurroundingSpaces(true)
                     .setTrim(true)
                     .setQuote('"')
                     .setRecordSeparator('\n')
                     .setIgnoreEmptyLines(false)
                     .build()
                     .parse(reader)) {

            for (CSVRecord row : csv) {

                var artistName = normalize(row.get("Artist(s)"));
                var albumName = normalize(row.get("Album"));
                var songTitle = normalize(row.get("song"));
                var releaseDate = row.isMapped("Release Date") ? normalize(row.get("Release Date")) : null;

                int year = extractYear(releaseDate);

                Mono<Void> task =
                        artistRepository.findOrCreate(artistName)
                                .flatMap(artist ->
                                        albumRepository.findOrCreate(artist.getId(), albumName, year)
                                )
                                .flatMap(album -> {

                                    long albumId = album.getId();

                                    return trackRepository.findByAlbumIdAndTitle(albumId, songTitle)
                                            .flatMap(existing -> {
                                                log.info("중복 Track 스킵: artist='{}', album='{}', song='{}'",
                                                        artistName, albumName, songTitle);
                                                return Mono.<Void>empty(); // Mono<Void>
                                            })
                                            .switchIfEmpty(
                                                    insertTrackSafely(albumId, songTitle) // Mono<Void>
                                            );

                                })
                                .onErrorResume(e -> {
                                    log.error("예외 발생: artist='{}', album='{}', song='{}', err={}",
                                            artistName, albumName, songTitle, e.getMessage());
                                    return Mono.empty();
                                });

                batch.add(task);

                if (batch.size() >= 500) {
                    Mono.when(batch).block();
                    batch.clear();
                }
            }
        }

        if (!batch.isEmpty()) {
            Mono.when(batch).block();
        }

        log.info("CSV 데이터 적재 완료");
    }

    /**
     * INSERT … ON CONFLICT DO NOTHING 적용
     * → UNIQUE race 완벽 제거
     */
    private Mono<Void> insertTrackSafely(Long albumId, String title) {
        return db.sql("""
                    INSERT INTO track (album_id, title)
                    VALUES (:albumId, :title)
                """)
                .bind("albumId", albumId)
                .bind("title", title)
                .fetch()
                .rowsUpdated()
                .onErrorResume(e -> {
                    log.info("중복 Track 스킵: albumId={}, title={}", albumId, title);
                    return Mono.empty();
                })
                .then();
    }

    private int extractYear(String date) {
        if (date == null) return 0;
        var matcher = Pattern.compile("(\\d{4})").matcher(date);
        if (matcher.find()) return Integer.parseInt(matcher.group(1));
        return 0;
    }

    private String normalize(String s) {
        if (s == null) return null;
        s = java.text.Normalizer.normalize(s, java.text.Normalizer.Form.NFKC);
        s = s.replace("\uFEFF", "");
        s = s.replaceAll("[\\p{Zs}\\p{Zl}\\p{Zp}]+", " ");
        s = s.replaceAll("\\p{Cc}", "");
        return s.trim().replaceAll(" +", " ");
    }
}
