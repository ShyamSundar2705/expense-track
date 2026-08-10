-- ============================================================
-- Student Expense Tracker - Database Schema
-- Run this in MySQL before starting the application
-- ============================================================

CREATE DATABASE IF NOT EXISTS expense_tracker;
USE expense_tracker;

-- Categories table
CREATE TABLE IF NOT EXISTS categories (
    id        BIGINT AUTO_INCREMENT PRIMARY KEY,
    name      VARCHAR(50) NOT NULL UNIQUE,
    icon      VARCHAR(10) NOT NULL DEFAULT '💰'
);

-- Expenses table
CREATE TABLE IF NOT EXISTS expenses (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    title         VARCHAR(100)   NOT NULL,
    amount        DECIMAL(10, 2) NOT NULL,
    category_id   BIGINT         NOT NULL,
    expense_date  DATE           NOT NULL,
    notes         VARCHAR(255),
    created_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at    TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_category FOREIGN KEY (category_id) REFERENCES categories (id)
);

-- Seed default categories
INSERT IGNORE INTO categories (name, icon) VALUES
    ('Food',        '🍕'),
    ('Transport',   '🚌'),
    ('Books',       '📚'),
    ('Housing',     '🏠'),
    ('Healthcare',  '🏥'),
    ('Entertainment','🎮'),
    ('Clothing',    '👕'),
    ('Other',       '💡');

-- Dev sample expenses live in data.sql (dev seed only, not part of production DDL).
