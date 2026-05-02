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

INSERT INTO hospital
(name, description, hospital_date, status, location, contact_number, total_beds)
VALUES
('KLEF General Hospital', 'Multi-speciality hospital', '2026-05-02', 'Active', 'Vijayawada', '9876543210', 250);

SELECT * FROM hospital;

SELECT * FROM hospital WHERE id = 1;
