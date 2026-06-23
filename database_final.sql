-- ============================================================
-- Job Portal Management System - FINAL Production Schema
-- Run this ONCE to set up or reset the database.
-- ============================================================

DROP DATABASE IF EXISTS job_portal_db;
CREATE DATABASE job_portal_db;
USE job_portal_db;

-- ---------------------------------------------------------------
-- Users table (role: Admin | JobSeeker)
-- status: Active | Inactive
-- password stored as SHA-256 hex
-- ---------------------------------------------------------------
CREATE TABLE users (
    user_id   INT AUTO_INCREMENT PRIMARY KEY,
    name      VARCHAR(100) NOT NULL,
    email     VARCHAR(100) UNIQUE NOT NULL,
    password  VARCHAR(255) NOT NULL,
    phone     VARCHAR(20),
    role      VARCHAR(50)  DEFAULT 'JobSeeker',
    status    VARCHAR(20)  DEFAULT 'Active'
);

-- ---------------------------------------------------------------
-- Jobs table
-- ---------------------------------------------------------------
CREATE TABLE jobs (
    job_id           INT AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(100) NOT NULL,
    company          VARCHAR(100) NOT NULL,
    location         VARCHAR(100),
    salary           VARCHAR(50),
    description      TEXT,
    job_type         VARCHAR(50),
    experience_level VARCHAR(50),
    requirements     TEXT,
    deadline         DATE,
    posted_by        INT,
    FOREIGN KEY (posted_by) REFERENCES users(user_id) ON DELETE SET NULL
);

-- ---------------------------------------------------------------
-- Applications table
-- ---------------------------------------------------------------
CREATE TABLE applications (
    application_id   INT AUTO_INCREMENT PRIMARY KEY,
    job_id           INT NOT NULL,
    job_seeker_id    INT NOT NULL,
    status           VARCHAR(20) DEFAULT 'Pending',
    application_date DATE,
    resume_path      VARCHAR(500),
    FOREIGN KEY (job_id)        REFERENCES jobs(job_id)  ON DELETE CASCADE,
    FOREIGN KEY (job_seeker_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- ---------------------------------------------------------------
-- Resume table (one row per job seeker, UPSERT-friendly)
-- ---------------------------------------------------------------
CREATE TABLE resume (
    resume_id     INT AUTO_INCREMENT PRIMARY KEY,
    job_seeker_id INT NOT NULL UNIQUE,
    address       VARCHAR(255),
    education     TEXT,
    skills        TEXT,
    experience    TEXT,
    resume_path   VARCHAR(500),
    FOREIGN KEY (job_seeker_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- ---------------------------------------------------------------
-- Seed data
-- Passwords are SHA-256 hashed:
--   admin123  -> 240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9
--   john123   -> a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3
-- ---------------------------------------------------------------
INSERT INTO users (name, email, password, phone, role, status) VALUES
('Admin User',  'admin@jobportal.com', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9', '9841000001', 'Admin',     'Active'),
('John Seeker', 'john@example.com',   'a665a45920422f9d417e4867efdc4fb8a04a1f3fff1fa07e998e86f7f7a27ae3', '9841000002', 'JobSeeker', 'Active');

-- Seed some sample jobs (posted_by = 1 = Admin)
INSERT INTO jobs (title, company, location, salary, description, job_type, experience_level, requirements, deadline, posted_by) VALUES
('Java Backend Developer',  'Tech Corp',     'Kathmandu',  '80000',  'Develop and maintain Java-based backend services.', 'Full-Time', 'Mid-Level', 'Java, Spring Boot, MySQL', '2026-08-01', 1),
('Frontend Developer',      'Web Solutions', 'Lalitpur',   '60000',  'Build responsive UIs using React and CSS.',          'Full-Time', 'Junior',    'HTML, CSS, JavaScript, React', '2026-08-15', 1),
('Database Administrator',  'Data Inc',      'Bhaktapur',  '75000',  'Design and manage relational databases.',            'Part-Time', 'Senior',    'MySQL, PostgreSQL, Oracle', '2026-07-30', 1);
