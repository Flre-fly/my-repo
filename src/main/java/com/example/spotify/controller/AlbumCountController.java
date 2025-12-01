package com.example.spotify.controller;

import com.example.spotify.dto.AlbumCountResponse;
import com.example.spotify.repository.AlbumQueryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@Slf4j
@RestController
@RequestMapping("/albums")
@RequiredArgsConstructor
public class AlbumCountController {
    private final AlbumQueryRepository repo;

    @GetMapping("/count")
    public Flux<AlbumCountResponse> get(
            @RequestParam int year,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size
    ) {
        log.debug("GET /albums/count year={}, page={}, size={}", year, page, size);
        return repo.countByYear(year, page, size);
    }
}
