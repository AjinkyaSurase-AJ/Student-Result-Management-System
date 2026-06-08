CREATE DATABASE IF NOT EXISTS student_result_db;
USE student_result_db;

CREATE TABLE IF NOT EXISTS students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    roll_no VARCHAR(20) NOT NULL UNIQUE,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(80) NOT NULL,
    semester INT NOT NULL,
    email VARCHAR(120),
    phone VARCHAR(20),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS results (
    id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    subject1 INT NOT NULL,
    subject2 INT NOT NULL,
    subject3 INT NOT NULL,
    subject4 INT NOT NULL,
    subject5 INT NOT NULL,
    total INT NOT NULL,
    percentage DECIMAL(5,2) NOT NULL,
    grade VARCHAR(5) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_results_student
        FOREIGN KEY (student_id)
        REFERENCES students(id)
        ON DELETE CASCADE,
    CONSTRAINT uq_results_student UNIQUE (student_id)
);

INSERT INTO students (roll_no, name, course, semester, email, phone)
VALUES
    ('SRMS001', 'Aarav Sharma', 'BCA', 3, 'aarav@example.com', '9876543210'),
    ('SRMS002', 'Meera Patel', 'BCA', 3, 'meera@example.com', '9876543211')
ON DUPLICATE KEY UPDATE name = VALUES(name);

INSERT INTO results (student_id, subject1, subject2, subject3, subject4, subject5, total, percentage, grade)
SELECT id, 82, 76, 91, 68, 87, 404, 80.80, 'A'
FROM students
WHERE roll_no = 'SRMS001'
ON DUPLICATE KEY UPDATE total = VALUES(total), percentage = VALUES(percentage), grade = VALUES(grade);
