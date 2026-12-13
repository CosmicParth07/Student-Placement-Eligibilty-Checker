-- Sirf MySQL ke liye. Program table khud bana leta hai (CREATE TABLE IF NOT EXISTS),
-- bas database pehle banana padega:
CREATE DATABASE IF NOT EXISTS placement_db;
USE placement_db;

CREATE TABLE IF NOT EXISTS students (
    student_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    cgpa DOUBLE,
    tenth DOUBLE,
    twelfth DOUBLE,
    backlogs INT
);
