-- ============================================================
-- Student Expense Tracker - Dev seed data only. NOT for production.
-- Run after schema.sql if you want sample rows to look at locally.
-- ============================================================

USE expense_tracker;

INSERT INTO expenses (title, amount, category_id, expense_date, notes) VALUES
    ('Lunch at canteen',      80.00,  1, CURDATE(),              'Regular lunch'),
    ('Bus pass monthly',     500.00,  2, CURDATE(),              'Monthly bus pass'),
    ('Java Programming book',350.00,  3, DATE_SUB(CURDATE(), INTERVAL 2 DAY), 'For FSE prep'),
    ('Room rent',           3000.00,  4, DATE_SUB(CURDATE(), INTERVAL 5 DAY), 'PG rent'),
    ('Movie tickets',        250.00,  6, DATE_SUB(CURDATE(), INTERVAL 1 DAY), 'Weekend movie');
