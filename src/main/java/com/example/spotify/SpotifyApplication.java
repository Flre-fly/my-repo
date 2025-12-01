package com.example.spotify;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import lombok.extern.slf4j.Slf4j;

/**
 * Spring Boot 진입점.
 * 설계 의도:
 * - 데이터 로더 및 WebFlux API 빈들을 초기화하고 애플리케이션을 시작합니다.
 * - 로깅은 @Slf4j를 통해 일관되게 사용합니다.
 */
@Slf4j
@SpringBootApplication
public class SpotifyApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpotifyApplication.class, args);
        log.info("SpotifyApplication started");
    }

}
