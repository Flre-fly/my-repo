package com.example.spotify.service;

import com.example.spotify.domain.LikeHistory;
import com.example.spotify.repository.LikeHistoryRepository;
import com.example.spotify.repository.TrackLikeCountRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Slf4j
@Service
@RequiredArgsConstructor
public class LikeService {

    private final TrackLikeCountRepository countRepo;
    private final LikeHistoryRepository historyRepo;

    public Mono<Void> like(Long trackId) {
        log.debug("Like a track: {}", trackId);
        return countRepo.upsertAndIncrement(trackId)
                .then(historyRepo.save(LikeHistory.builder().trackId(trackId).build()))
                .then();
    }
}
