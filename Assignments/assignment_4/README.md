# Assignment 4 — Maven, IDE, and Debugging

## 1. Student Details

- **Name:** Baavana M
- **Assignment:** Assignment 4
- **Topic:** Maven, IDE, and Debugging
- **Project Name:** MavenDebugLab
- **Language:** Java
- **Build Tool:** Apache Maven
- **Testing Framework:** JUnit 5

## 2. Problem Statement

To create a Maven-based Java project using the standard directory structure, integrate an external dependency, execute Maven lifecycle phases, debug a logical defect using IDE debugging tools, and analyse Java stack traces.

## 3. Approach

1. Created a Java project using Maven archetype.
2. Followed the standard Maven directory structure.
3. Added JUnit 5 as an external dependency for unit testing.
4. Implemented a marks average calculator.
5. Introduced an intentional logical defect and identified it through debugging.
6. Corrected the calculation and verified it using JUnit test cases.
7. Executed Maven compile, test, and package phases.
8. Analysed Java exceptions using stack traces.

## 4. Project Structure

```text
assignment_4/
│
├── pom.xml
├── README.md
├── debugging_report.md
│
└── src/
    ├── main/
    │   └── java/
    │       └── com/hcl/
    │           ├── App.java
    │           └── StackTraceDemo.java
    │
    └── test/
        └── java/
            └── com/hcl/
                └── AppTest.java
```

## 5. External Dependency

**JUnit 5**

JUnit 5 is used to write and execute automated unit tests.

It verifies whether the methods produce the expected results.

Dependency configuration is maintained in `pom.xml`.

## 6. Maven Lifecycle Commands

| Command | Purpose |
|---|---|
| `mvn compile` | Compiles application source code |
| `mvn test` | Executes unit tests |
| `mvn package` | Creates the JAR package |
| `mvn clean` | Removes previously generated build files |

## 7. Debugging and Correction

An intentional logical defect was introduced in the average calculation.

**Incorrect expression:**

```java
return total / (marks.length - 1);
```

**Corrected expression:**

```java
return (double) total / marks.length;
```

The corrected program calculates the average accurately, including decimal results.

## 8. Testing

JUnit test cases were created to verify:

- Average of multiple marks.
- Average of a single mark.

The tests were executed using:

```powershell
mvn clean test
```

## 9. Stack Trace Analysis

An `ArithmeticException` example was used to understand division by zero.

The stack trace helps identify:

- Exception type.
- Error message.
- Source file and line number.
- Method call sequence.

The next debugging step is to inspect the statement and variables responsible for the exception.

## 10. Learning Outcomes

- Understood Maven project structure.
- Learned dependency management using `pom.xml`.
- Understood Maven lifecycle phases.
- Learned JUnit 5 unit testing.
- Identified and corrected logical errors.
- Understood IDE breakpoints and variable inspection.
- Learned to analyse Java stack traces.

## 11. Conclusion

Successfully created a Maven-based Java project, integrated JUnit 5, implemented unit tests, explored Maven build phases, and practised debugging and stack trace analysis.