-- =========================================
-- SQL COMMAND BUILDER OBJECT
-- DATABASE: CommandBuilderDB
-- =========================================

-- 1. CREATE DATABASE
CREATE DATABASE CommandBuilderDB;
GO

USE CommandBuilderDB;
GO

-- 2. CREATE TABLE
CREATE TABLE Students
(
    StudentID INT PRIMARY KEY,
    FullName VARCHAR(100) NOT NULL,
    Department VARCHAR(100) NOT NULL
);
GO

-- 3. INSERT RECORDS
INSERT INTO Students
(StudentID, FullName, Department)
VALUES
(1, 'Ahmed Ali', 'Computer Science'),
(2, 'Fatima Hassan', 'Information Technology'),
(3, 'Mohamed Omar', 'Software Engineering'),
(4, 'Amina Hassan', 'Database Management'),
(5, 'Hassan Mohamed', 'Cyber Security');
GO

-- 4. DISPLAY ALL STUDENTS
SELECT * FROM Students;
GO

-- 5. UPDATE STUDENT
UPDATE Students
SET Department = 'Artificial Intelligence'
WHERE StudentID = 3;
GO

-- 6. SEARCH STUDENT
SELECT *
FROM Students
WHERE StudentID = 1;
GO

-- 7. DELETE STUDENT
DELETE FROM Students
WHERE StudentID = 4;
GO

-- 8. DISPLAY FINAL RECORDS
SELECT * FROM Students;
GO