package com.example.spotify.dto;

/**
 * 아티스트별 연도별 앨범 수 에 대한 응답객체
 */
public record AlbumCountResponse(String artist, int year, Long count) {
}
