-- SQL script for Local Problem Reporter
CREATE DATABASE IF NOT EXISTS local_problem_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE local_problem_db;

CREATE TABLE IF NOT EXISTS users (
  id INT AUTO_INCREMENT PRIMARY KEY,
  name VARCHAR(100) NOT NULL,
  email VARCHAR(150) NOT NULL UNIQUE,
  password VARCHAR(255) NOT NULL,
  is_admin BOOLEAN DEFAULT FALSE
);

CREATE TABLE IF NOT EXISTS problems (
  id INT AUTO_INCREMENT PRIMARY KEY,
  user_id INT NOT NULL,
  title VARCHAR(255) NOT NULL,
  description TEXT,
  location VARCHAR(255),
  image_path VARCHAR(255),
  status VARCHAR(50) DEFAULT 'Open',
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Create an admin user (password: admin123 -- change after first login)
INSERT INTO users (name,email,password,is_admin) VALUES ('Admin','admin@example.com','admin123',TRUE);
