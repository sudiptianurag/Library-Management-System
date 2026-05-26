-- ================================================
--  Library Management System - Database Setup
--  Run this file in MySQL Workbench or terminal
-- ================================================

CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

-- Books table
CREATE TABLE IF NOT EXISTS books (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    title    VARCHAR(100) NOT NULL,
    author   VARCHAR(100) NOT NULL,
    quantity INT NOT NULL DEFAULT 1
);

-- Members table
CREATE TABLE IF NOT EXISTS members (
    id    INT AUTO_INCREMENT PRIMARY KEY,
    name  VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE
);

-- Issued books table
CREATE TABLE IF NOT EXISTS issued_books (
    id          INT AUTO_INCREMENT PRIMARY KEY,
    book_id     INT NOT NULL,
    member_id   INT NOT NULL,
    issue_date  DATE NOT NULL,
    return_date DATE DEFAULT NULL,
    FOREIGN KEY (book_id)   REFERENCES books(id)   ON DELETE CASCADE,
    FOREIGN KEY (member_id) REFERENCES members(id) ON DELETE CASCADE
);

-- Sample data to test the system
INSERT INTO books (title, author, quantity) VALUES
    ('The Pragmatic Programmer', 'Andrew Hunt', 3),
    ('Clean Code', 'Robert C. Martin', 2),
    ('Introduction to Algorithms', 'Thomas Cormen', 5),
    ('Head First Java', 'Kathy Sierra', 4);

INSERT INTO members (name, email) VALUES
    ('Sudipti Anurag', 'sudiptianurag@gmail.com'),
    ('Rahul Sharma', 'rahul.sharma@example.com');

SELECT 'Database setup complete!' AS Status;
