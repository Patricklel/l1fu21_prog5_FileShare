CREATE DATABASE IF NOT EXISTS fileshare_db
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE fileshare_db;

DROP TABLE IF EXISTS file_shares;
DROP TABLE IF EXISTS files;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT NOT NULL AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL,
    email VARCHAR(120) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'ROLE_USER',
    PRIMARY KEY (id),
    CONSTRAINT uk_users_username UNIQUE (username),
    CONSTRAINT uk_users_email UNIQUE (email),
    CONSTRAINT chk_users_role CHECK (role IN ('ROLE_USER', 'ROLE_ADMIN'))
);

CREATE TABLE IF NOT EXISTS files (
    id BIGINT NOT NULL AUTO_INCREMENT,
    title VARCHAR(150) NOT NULL,
    description TEXT NULL,
    file_name VARCHAR(255) NOT NULL,
    extension VARCHAR(30) NOT NULL,
    content_type VARCHAR(150) NOT NULL,
    file_size BIGINT NOT NULL,
    content LONGBLOB NOT NULL,
    created_at DATETIME(6) NOT NULL,
    owner_id BIGINT NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT fk_files_owner FOREIGN KEY (owner_id) REFERENCES users (id) ON DELETE CASCADE
);

CREATE TABLE IF NOT EXISTS file_shares (
    id BIGINT NOT NULL AUTO_INCREMENT,
    file_id BIGINT NOT NULL,
    shared_with_user_id BIGINT NOT NULL,
    shared_at DATETIME(6) NOT NULL,
    PRIMARY KEY (id),
    CONSTRAINT uk_file_shares_file_user UNIQUE (file_id, shared_with_user_id),
    CONSTRAINT fk_file_shares_file FOREIGN KEY (file_id) REFERENCES files (id) ON DELETE CASCADE,
    CONSTRAINT fk_file_shares_user FOREIGN KEY (shared_with_user_id) REFERENCES users (id) ON DELETE CASCADE
);
