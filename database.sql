CREATE DATABASE IF NOT EXISTS quiz_db;
USE quiz_db;
CREATE TABLE IF NOT EXISTS quiz_results (
    id INT PRIMARY KEY AUTO_INCREMENT,
    category VARCHAR(100) NOT NULL,
    total_questions INT NOT NULL,
    correct_answers INT NOT NULL,
    percentage DOUBLE NOT NULL,
    quiz_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
SELECT * FROM quiz_results;