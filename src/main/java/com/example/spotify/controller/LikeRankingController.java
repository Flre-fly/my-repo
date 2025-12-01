package com.example.spotify.controller;

import com.example.spotify.dto.TopLikeResponse;
import com.example.spotify.service.LikeRankingService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;


@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/tracks")
public class LikeRankingController {
    private static final int TOP_N = 10;
    private final LikeRankingService service;

    @GetMapping("/likes/top10")
    public Flux<TopLikeResponse> top10() {
        log.debug("GET /tracks/likes/top10");
        return service.top(TOP_N);
    }
}