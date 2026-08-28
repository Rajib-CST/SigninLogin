CREATE DATABASE studentdb;

USE studentdb;

CREATE TABLE users (
    email VARCHAR(100) PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    password VARCHAR(100) NOT NULL,
    contact VARCHAR(15),
    gender ENUM('Male', 'Female'),
    dob DATE
);