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

-- Sample data (optional - remove in production)
INSERT INTO expenses (title, amount, category_id, expense_date, notes) VALUES
    ('Lunch at canteen',      80.00,  1, CURDATE(),              'Regular lunch'),
    ('Bus pass monthly',     500.00,  2, CURDATE(),              'Monthly bus pass'),
    ('Java Programming book',350.00,  3, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'For FSE prep'),
    ('Room rent',           3000.00,  4, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'PG rent'),
    ('Movie tickets',        250.00,  6, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'Weekend movie');
