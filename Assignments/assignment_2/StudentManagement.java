package Assignments.assignment_2;

import java.util.ArrayList;
import java.util.Optional;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;

public class StudentManagement {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();

        students.add(new Student(101, "Arun", 85));
        students.add(new Student(102, "Priya", 90));
        students.add(new Student(103, "Ravi", 45));
        students.add(new Student(104, "Anita", 95));
        students.add(new Student(105, "Kiran", 40));
        students.add(new Student(106, "Meera", 88));
        students.add(new Student(107, "Vikram", 92));
        students.add(new Student(108, "Nisha", 35));
        students.add(new Student(109, "Rohit", 83));
        students.add(new Student(110, "Sanya", 89));

        // Display all students
        System.out.println("ALL STUDENTS");
        for (Student s : students) {
            System.out.println(s.id + " " + s.name + " " + s.marks);
        }

        // Predicate - Filter passed students
        Predicate<Student> isPassed = student -> student.marks >= 50;

        // System.out.println("\nPASSED STUDENTS");
        // students.stream()
        //         .filter(isPassed)
        //         .forEach(s -> System.out.println(s.name + " - " + s.marks));

        // Function - Convert student into String
        Function<Student, String> displayStudent =
                student -> student.id + " - " + student.name + " - " + student.marks;

        // Consumer - Print the result
        Consumer<String> printStudent = System.out::println;

        // System.out.println("\nSTUDENT DISPLAY");
        // students.stream()
        //         .map(displayStudent)
        //         .forEach(printStudent);

        // Stream operations
        long passedCount = students.stream()
                .filter(isPassed)
                .count();

        int highestMarks = students.stream()
                .mapToInt(student -> student.marks)
                .max()
                .orElse(0);

        double averageMarks = students.stream()
                .mapToInt(student -> student.marks)
                .average()
                .orElse(0.0);

        System.out.println("\nSTUDENT STATISTICS");
        System.out.println("Passed Students: " + passedCount);
        System.out.println("Highest Marks: " + highestMarks);
        System.out.println("Average Marks: " + averageMarks);

        // Optional - Find student safely
        System.out.println("\nOPTIONAL SEARCH");

        Optional<Student> result = students.stream()
                .filter(s -> s.id == 101)
                .findFirst();

        result.ifPresentOrElse(
                student -> System.out.println("Found: " + student.name),
                () -> System.out.println("Student not found")
        );

        Optional<Student> missing = students.stream()
                .filter(s -> s.id == 115)
                .findFirst();

        missing.ifPresentOrElse(
                student -> System.out.println("Found: " + student.name),
                () -> System.out.println("Student not found")
        );

        // Text Blocks and Switch Expressions
        System.out.println("\nSTUDENT REPORTS");

        students.forEach(student -> {

            String grade = switch (student.marks / 10) {
                case 10, 9 -> "A";
                case 8 -> "B";
                case 7 -> "C";
                case 6 -> "D";
                default -> "F";
            };

            String report = """
                    ------------------------
                    STUDENT REPORT
                    ------------------------
                    ID: %d
                    Name: %s
                    Marks: %d
                    Grade: %s
                    ------------------------
                    """.formatted(
                    student.id,
                    student.name,
                    student.marks,
                    grade
            );

            System.out.println(report);
        });
    }
}