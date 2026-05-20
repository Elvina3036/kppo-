CREATE TABLE IF NOT EXISTS app_version (
                                           id BIGSERIAL PRIMARY KEY,
                                           version VARCHAR(255),
    platform VARCHAR(255),
    release_date TIMESTAMP,
    changelog VARCHAR(255),
    update_type VARCHAR(255),
    active BOOLEAN
    );

CREATE TABLE IF NOT EXISTS user_device (
                                           id BIGSERIAL PRIMARY KEY,
                                           user_id VARCHAR(255),
    platform VARCHAR(255),
    current_version VARCHAR(255),
    last_seen TIMESTAMP
    );

CREATE TABLE IF NOT EXISTS update_log (
                                          id BIGSERIAL PRIMARY KEY,
                                          user_id VARCHAR(255),
    platform VARCHAR(255),
    installed_version VARCHAR(255),
    installed_at TIMESTAMP
    );