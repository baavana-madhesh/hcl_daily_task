# Day 18 – Relational Database Concepts

## Objective
Understand relational database concepts, normalization, keys, relationships, cardinalities and ER diagram design.

## Topics Covered
- Relational database concepts
- Tables, rows and columns
- Primary keys, foreign keys and candidate keys
- One-to-One, One-to-Many and Many-to-Many relationships
- Database normalization: 1NF, 2NF and 3NF
- Insertion, update and deletion anomalies
- RDBMS vs NoSQL
- ACID properties

## Task 1 – Normalization Workshop

**File:** `Task1_Normalization_Workshop.md`

Activities:
- Started with a flat college registration table.
- Identified partial and transitive dependencies.
- Normalized the design into 1NF, 2NF and 3NF.
- Created Student, Faculty, Course and Registration tables in MySQL.
- Inserted sample records.
- Verified the normalized tables using SQL JOIN operations.

**Result:** Successfully retrieved all four registration records.

## Task 2 – Mentor-Mentee Project ER Diagram

**File:** `Task2_Project_ER_Diagram.md`

Designed a relational database for the Mentor-Mentee Session Booking Platform.

Entities:
1. User
2. Mentor
3. Mentee
4. Skill
5. MentorSkill
6. Availability
7. Session
8. LearningGoal
9. GoalProgress
10. SessionNote
11. ActionItem
12. Feedback
13. MentorMatch

Activities:
- Identified entities and attributes.
- Defined primary keys and foreign keys.
- Established relationships and cardinalities.
- Created a complete Mermaid ER diagram.
- Explained 1NF, 2NF and 3NF compliance.

## Learning Outcome

By completing Day 18, I learned how to design relational databases, identify relationships, normalize tables and implement a database structure that reduces redundancy and maintains data consistency.

## Tools Used
- MySQL
- MySQL Workbench
- VS Code
- Git and GitHub