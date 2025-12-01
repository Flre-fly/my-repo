-- PostgreSQL schema for Spotify assignment

CREATE TABLE IF NOT EXISTS artist (
    id BIGSERIAL PRIMARY KEY,
    name TEXT NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS album (
    id BIGSERIAL PRIMARY KEY,
    artist_id BIGINT NOT NULL REFERENCES artist(id) ON DELETE CASCADE,
    title TEXT NOT NULL,
    release_year INTEGER,
    CONSTRAINT uq_album UNIQUE (artist_id, title)
);

CREATE TABLE IF NOT EXISTS track (
    id BIGSERIAL PRIMARY KEY,
    album_id BIGINT NOT NULL REFERENCES album(id) ON DELETE CASCADE,
    title TEXT NOT NULL,
    CONSTRAINT uq_track UNIQUE (album_id, title)
);

CREATE TABLE IF NOT EXISTS like_history (
    id BIGSERIAL PRIMARY KEY,
    track_id BIGINT NOT NULL REFERENCES track(id) ON DELETE CASCADE,
    created_at TIMESTAMP NOT NULL DEFAULT NOW()
);

-- Keep aggregated like counts for quick reads
CREATE TABLE IF NOT EXISTS track_like_count (
    track_id BIGINT PRIMARY KEY REFERENCES track(id) ON DELETE CASCADE,
    like_count BIGINT NOT NULL DEFAULT 0
);

-- Indexing strategy
CREATE INDEX IF NOT EXISTS idx_album_release_year ON album (release_year);
CREATE INDEX IF NOT EXISTS idx_album_artist ON album (artist_id);
CREATE INDEX IF NOT EXISTS idx_track_album ON track (album_id);
CREATE INDEX IF NOT EXISTS idx_like_history_track ON like_history (track_id);
CREATE INDEX IF NOT EXISTS idx_like_history_created_at ON like_history (created_at);
