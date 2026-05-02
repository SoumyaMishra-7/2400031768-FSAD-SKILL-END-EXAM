CREATE DATABASE IF NOT EXISTS fsadendexam;

USE fsadendexam;

CREATE TABLE IF NOT EXISTS hospital (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    hospital_date DATE,
    status VARCHAR(30),
    location VARCHAR(100),
    contact_number VARCHAR(20),
    total_beds INT
);
