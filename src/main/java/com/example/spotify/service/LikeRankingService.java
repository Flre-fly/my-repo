package com.example.spotify.service;

import com.example.spotify.dto.TopLikeResponse;
import com.example.spotify.repository.LikeHistoryRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Slf4j
@Service
public class LikeRankingService {

    private final LikeHistoryRepository historyRepo;

    public LikeRankingService(LikeHistoryRepository historyRepo) {
        this.historyRepo = historyRepo;
    }

    /**
     * 최근 1시간 좋아요 상위 N개 트랙을 반환합니다.
     */
    public Flux<TopLikeResponse> top(int n) {
        log.debug("Calculating top10 like ranking for last hour");
        return historyRepo.findTop10ByLastHour(n);
    }
}
