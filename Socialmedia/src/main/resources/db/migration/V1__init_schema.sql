CREATE TABLE IF NOT EXISTS users (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255),
    profile_pic_url VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS posts (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255),
    body VARCHAR(255),
    "timestamp" TIMESTAMP(6),
    user_id BIGINT
);

CREATE INDEX IF NOT EXISTS idx_posts_user_id ON posts (user_id);