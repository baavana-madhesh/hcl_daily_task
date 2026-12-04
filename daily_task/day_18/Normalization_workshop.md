# Day 18 – Task 1: Normalization Workshop

## 1. Original College Registration Table

The college registration system initially stores student, course, faculty, and fee details in a single table.

### Original Table: college_registrations

| student_id | student_name | course_id | course_name | faculty_name | fees |
|---|---|---|---|---|---:|
| 101 | Arun | C01 | Java | Ravi | 5000 |
| 101 | Arun | C02 | SQL | Kumar | 3000 |
| 102 | Priya | C01 | Java | Ravi | 5000 |
| 103 | Kumar | C02 | SQL | Kumar | 3000 |

### Problems in the Original Table

1. Student details are repeated.
2. Course information is duplicated.
3. Faculty information is repeated.
4. Updating fees or faculty details requires multiple updates.
5. The design can cause insertion, update, and deletion anomalies.

**Objective:** Normalize this table into First Normal Form (1NF), Second Normal Form (2NF), and Third Normal Form (3NF).

## 2. First Normal Form (1NF)

### Rules
- Every cell must contain a single atomic value.
- Each row must be uniquely identifiable.
- No repeating groups or multiple values in a cell.

### 1NF Table: college_registrations_1nf

| student_id | student_name | course_id | course_name | faculty_name | fees |
|---|---|---|---|---|---:|
| 101 | Arun | C01 | Java | Ravi | 5000 |
| 101 | Arun | C02 | SQL | Kumar | 3000 |
| 102 | Priya | C01 | Java | Ravi | 5000 |
| 103 | Kumar | C02 | SQL | Kumar | 3000 |

### Observation

The original data already contains atomic values, with one course registration per row.

Therefore, no structural change is required to achieve 1NF.

### Result

**1NF Achieved:** Every cell contains a single value, and each registration can be identified using the combination of student_id and course_id.
## 3. Second Normal Form (2NF)

### Rules
- The table must satisfy 1NF.
- No partial dependency should exist.
- Every non-key attribute must depend on the entire candidate key.

### Identifying Partial Dependencies

Composite Primary Key: (student_id, course_id)

Functional dependencies:

- student_id → student_name
- course_id → course_name
- course_id → faculty_name
- course_id → fees

The non-key attributes depend only on a part of the composite key. Therefore, partial dependencies exist.

### Decomposition into 2NF

#### Student Table

| student_id (PK) | student_name |
|---|---|
| 101 | Arun |
| 102 | Priya |
| 103 | Kumar |

#### Course Table

| course_id (PK) | course_name | faculty_name | fees |
|---|---|---|---:|
| C01 | Java | Ravi | 5000 |
| C02 | SQL | Kumar | 3000 |

#### Registration Table

| student_id (PK, FK) | course_id (PK, FK) |
|---|---|
| 101 | C01 |
| 101 | C02 |
| 102 | C01 |
| 103 | C02 |

### Result

**2NF Achieved:** Partial dependencies have been removed by separating student, course, and registration information into different tables.

## 4. Third Normal Form (3NF)

### Rules
- The table must satisfy 2NF.
- No transitive dependency should exist between non-key attributes and candidate keys.

### Identifying Transitive Dependency

In the Course table:

- course_id → faculty_id
- faculty_id → faculty_name

Therefore:

course_id → faculty_id → faculty_name

The faculty_name depends indirectly on course_id through faculty_id.

This creates a transitive dependency.

### Decomposition into 3NF

#### 1. Student Table

| student_id (PK) | student_name |
|---|---|
| 101 | Arun |
| 102 | Priya |
| 103 | Kumar |

#### 2. Faculty Table

| faculty_id (PK) | faculty_name |
|---|---|
| F01 | Ravi |
| F02 | Kumar |

#### 3. Course Table

| course_id (PK) | course_name | fees | faculty_id (FK) |
|---|---|---:|---|
| C01 | Java | 5000 | F01 |
| C02 | SQL | 3000 | F02 |

#### 4. Registration Table

| student_id (PK, FK) | course_id (PK, FK) |
|---|---|
| 101 | C01 |
| 101 | C02 |
| 102 | C01 |
| 103 | C02 |

### Final Functional Dependencies

- student_id → student_name
- faculty_id → faculty_name
- course_id → course_name, fees, faculty_id
- (student_id, course_id) → Registration record

### Result

**3NF Achieved:** Student, faculty, and course information are stored independently. Transitive dependencies have been removed.

### Advantages
1. Reduces duplicate data.
2. Prevents insertion, update, and deletion anomalies.
3. Improves data consistency.
4. Makes database maintenance easier.

## 5. SQL Implementation and Testing

The normalized database was successfully implemented using MySQL.

### Tables Created
1. Student
2. Faculty
3. Course
4. Registration

### SQL Concepts Used
- CREATE TABLE
- PRIMARY KEY
- FOREIGN KEY
- Composite Primary Key
- INSERT INTO
- INNER JOIN

### Testing Result

The JOIN query successfully retrieved all four student registrations with their corresponding course, faculty, and fee details.

**Expected Records:** 4

**Actual Records:** 4

**Status:** PASSED

## 6. Final Conclusion

The college registration database was successfully normalized up to Third Normal Form (3NF).

Partial and transitive dependencies were removed by separating student, course, and faculty information into independent tables.

The final design improves data consistency, minimizes duplication, and prevents insertion, update, and deletion anomalies.

