-- Create Job Portal Database
CREATE DATABASE IF NOT EXISTS job_portal_db;

USE job_portal_db;

-- Drop tables in order of foreign key dependency
DROP TABLE IF EXISTS resume;
DROP TABLE IF EXISTS applications;
DROP TABLE IF EXISTS jobs;
DROP TABLE IF EXISTS users;

-- Users table
CREATE TABLE IF NOT EXISTS users (
  user_id   INT AUTO_INCREMENT PRIMARY KEY,
  name      VARCHAR(100) NOT NULL,
  email     VARCHAR(100) UNIQUE NOT NULL,
  password  VARCHAR(100) NOT NULL,
  phone     VARCHAR(20),
  role      VARCHAR(50) DEFAULT 'JobSeeker',
  status    VARCHAR(20) DEFAULT 'Active'
);

-- Jobs table
CREATE TABLE IF NOT EXISTS jobs (
    job_id           INT AUTO_INCREMENT PRIMARY KEY,
    title            VARCHAR(100) NOT NULL,
    company          VARCHAR(100) NOT NULL,
    location         VARCHAR(100),
    salary           VARCHAR(100),
    description      TEXT,
    job_type         VARCHAR(50),
    experience_level VARCHAR(50),
    requirements     TEXT,
    deadline         DATE,
    posted_by        INT,
    FOREIGN KEY (posted_by) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Applications table
CREATE TABLE IF NOT EXISTS applications (
    application_id   INT AUTO_INCREMENT PRIMARY KEY,
    job_id           INT NOT NULL,
    job_seeker_id    INT NOT NULL,
    status           VARCHAR(20) DEFAULT 'Pending',
    application_date DATE,
    resume_path      VARCHAR(255),
    FOREIGN KEY (job_id) REFERENCES jobs(job_id) ON DELETE CASCADE,
    FOREIGN KEY (job_seeker_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Resume table
CREATE TABLE IF NOT EXISTS resume (
    resume_id     INT AUTO_INCREMENT PRIMARY KEY,
    job_seeker_id INT UNIQUE NOT NULL,
    address       VARCHAR(255),
    education     VARCHAR(255),
    skills        VARCHAR(255),
    experience    VARCHAR(255),
    resume_path   VARCHAR(255),
    FOREIGN KEY (job_seeker_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Insert seed users with hashed passwords
-- admin123 -> JAvlGPq9JyTdtvBO6x2llnRI1+gxwIyPqCKAn3THIKk=
-- john123  -> tLWXxxSo9JED2k2rAmavDuCuT4V1JQqEhVw9dpQc1CI=
INSERT INTO users (name, email, password, phone, role, status) 
VALUES ('Admin User', 'admin@jobportal.com', 'JAvlGPq9JyTdtvBO6x2llnRI1+gxwIyPqCKAn3THIKk=', '9841000001', 'Admin', 'Active')
ON DUPLICATE KEY UPDATE name=name;

INSERT INTO users (name, email, password, phone, role, status) 
VALUES ('John Seeker', 'john@example.com', 'tLWXxxSo9JED2k2rAmavDuCuT4V1JQqEhVw9dpQc1CI=', '9841000002', 'JobSeeker', 'Active')
ON DUPLICATE KEY UPDATE name=name;
