# Student Performance Analytics and Management System

## 1. Project Description

The Student Performance Analytics and Management System is a Java application developed to manage student academic records and generate department-wise performance reports.

The application uses Modern Java features (Java 8–21), including Lambda Expressions, Functional Interfaces, Streams API, Collectors, Optional, Comparator, Immutable Collections, and CompletableFuture.

## 2. Technologies Used

- Java 8–21
- VS Code
- Java Streams API
- Functional Programming
- CompletableFuture

## 3. Project Structure

```text
assessment_1/
│
├── Student.java
├── Main.java
└── README.md
```

## 4. Student Class

The Student class maintains the following attributes:

- Student ID
- Student Name
- Department
- Semester
- Marks in three subjects

It also provides methods to calculate total marks and percentage.

## 5. Functionalities Implemented

1. Added 10 student records.
2. Displayed all student details.
3. Filtered students scoring above 75% using Predicate and Streams.
4. Calculated average marks using `mapToDouble()` and `average()`.
5. Identified the highest-scoring student using `max()`.
6. Grouped students by department using `Collectors.groupingBy()`.
7. Sorted students in descending order using Comparator.
8. Retrieved the top 3 students using `sorted()` and `limit()`.
9. Used Optional to handle unavailable student records.
10. Generated department-wise performance statistics.
11. Generated the performance report asynchronously using CompletableFuture.
12. Used immutable collections with `List.of()`.

## 6. Java Concepts Used

| Concept | Implementation |
|---|---|
| Lambda Expressions | `student -> ...` |
| Method References | `Student::getTotal` |
| Predicate | `Predicate<Student>` |
| Streams API | `stream()` |
| Filtering | `filter()` |
| Numeric Streams | `mapToDouble()` |
| Average | `average()` |
| Maximum | `max()` |
| Sorting | `sorted()` |
| Comparator | `comparingDouble()` |
| Grouping | `groupingBy()` |
| Collectors | `summarizingDouble()` |
| Optional | `Optional<Student>` |
| Immutable Collections | `List.of()` |
| Asynchronous Programming | `CompletableFuture.supplyAsync()` |

## 7. Sample Output

### Total Students

```text
Total Students: 10
```

### Students Scoring Above 75%

```text
Arun - 85.0%
Priya - 82.66666666666667%
Divya - 92.33333333333333%
Sneha - 87.66666666666667%
Meena - 95.0%
Nisha - 85.33333333333333%
```

### Average Marks

```text
========== AVERAGE MARKS ==========
Average Total Marks: 240.8
```

### Topper Details

```text
========== TOPPER ==========
Topper Name: Meena
Department: EEE
Total Marks: 285.0
Percentage: 95.0%
```

### Department-wise Grouping

```text
CSE:
Arun - 255.0
Divya - 277.0
Vijay - 225.0

IT:
Priya - 248.0
Rahul - 180.0
Ajay - 212.0

ECE:
Karthik - 207.0
Sneha - 263.0

EEE:
Meena - 285.0
Nisha - 256.0
```

### Top 3 Students

```text
Meena - 285.0
Divya - 277.0
Sneha - 263.0
```

### Student Search

```text
Student Found!
ID: 105
Name: Rahul
Department: IT
Total Marks: 180.0
```

### Department-wise Performance Statistics

```text
Department: CSE
Number of Students: 3
Average Marks: 252.33333333333334
Highest Marks: 277.0

Department: ECE
Number of Students: 2
Average Marks: 235.0
Highest Marks: 263.0

Department: EEE
Number of Students: 2
Average Marks: 270.5
Highest Marks: 285.0

Department: IT
Number of Students: 3
Average Marks: 213.33333333333334
Highest Marks: 248.0
```

### Asynchronous Performance Report

```text
DEPARTMENT-WISE PERFORMANCE REPORT

Department: CSE
Student Count: 3
Average Marks: 252.33333333333334
Highest Marks: 277.0

Department: ECE
Student Count: 2
Average Marks: 235.0
Highest Marks: 263.0

Department: EEE
Student Count: 2
Average Marks: 270.5
Highest Marks: 285.0

Department: IT
Student Count: 3
Average Marks: 213.33333333333334
Highest Marks: 248.0
```

## 8. How to Execute

### Step 1: Compile

```bash
javac Student.java Main.java
```

### Step 2: Run

```bash
java Main
```

## 9. Expected Learning Outcomes

- Understanding Java Functional Programming.
- Applying Streams API for data processing.
- Using Predicate and Lambda Expressions.
- Performing sorting, filtering, and grouping operations.
- Handling missing records using Optional.
- Working with immutable collections.
- Implementing asynchronous tasks using CompletableFuture.

## 10. Conclusion

The Student Performance Analytics and Management System demonstrates how modern Java features can simplify academic record management and data analysis.

It provides efficient student filtering, sorting, department-wise statistics, topper identification, and asynchronous report generation using Java functional programming concepts.