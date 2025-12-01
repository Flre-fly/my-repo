package com.example.spotify.controller;

import com.example.spotify.service.LikeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/tracks")
public class LikeController {
    private final LikeService likeService;

    @PostMapping("/{id}/likes")
    public Mono<Void> like(@PathVariable long id) {
        log.debug("POST /tracks/{}/likes", id);
        return likeService.like(id);
    }
}