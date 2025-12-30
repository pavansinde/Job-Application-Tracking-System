CREATE DATABASE job_tracker;
USE job_tracker;

CREATE TABLE jobs (
    job_id INT AUTO_INCREMENT PRIMARY KEY,
    company_name VARCHAR(100),
    job_role VARCHAR(100),
    location VARCHAR(100)
);
