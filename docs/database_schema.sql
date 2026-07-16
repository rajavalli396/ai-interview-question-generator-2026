-- =========================================================
-- AI Interview Question Generator - Database Schema
-- Target: MySQL 8.x
-- Note: Hibernate (spring.jpa.hibernate.ddl-auto=update) will
-- auto-create/update these tables on application startup.
-- This script is provided for manual setup / review / grading.
-- =========================================================

CREATE DATABASE IF NOT EXISTS interview_generator_db
  CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE interview_generator_db;

-- ---------------------------------------------------------
-- Table: users
-- ---------------------------------------------------------
CREATE TABLE IF NOT EXISTS users (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(100)  NOT NULL,
    email         VARCHAR(150)  NOT NULL,
    password      VARCHAR(255)  NOT NULL,
    role          VARCHAR(20)   NOT NULL DEFAULT 'USER',
    created_date  DATETIME      NOT NULL,
    CONSTRAINT uq_users_email UNIQUE (email)
) ENGINE=InnoDB;

-- ---------------------------------------------------------
-- Table: interview_history
-- ---------------------------------------------------------
CREATE TABLE IF NOT EXISTS interview_history (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    technology    VARCHAR(100)  NOT NULL,
    difficulty    VARCHAR(30)   NOT NULL,
    experience    VARCHAR(30)   NOT NULL,
    questions     LONGTEXT,
    answers       LONGTEXT,
    tips          LONGTEXT,
    created_date  DATETIME      NOT NULL,
    user_id       BIGINT        NOT NULL,
    CONSTRAINT fk_history_user FOREIGN KEY (user_id)
        REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE INDEX idx_history_user_id ON interview_history(user_id);
CREATE INDEX idx_history_created_date ON interview_history(created_date);

-- ---------------------------------------------------------
-- Sample seed data (optional - for demo/testing only)
-- Password below is bcrypt hash for "password123"
-- ---------------------------------------------------------
-- INSERT INTO users (name, email, password, role, created_date)
-- VALUES ('Demo User', 'demo@example.com',
--         '$2a$10$replace.with.a.real.bcrypt.hash.generated.by.the.app',
--         'USER', NOW());
