package Assignments.assignment_1;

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

        System.out.println("\nSTUDENTS >50 MARKS");
        students.stream()
                .filter(isPassed)
                .forEach(s -> System.out.println(s.name + " - " + s.marks));

        // Function - Convert student into String
        Function<Student, String> displayStudent =
                student -> student.id + " - " + student.name + " - " + student.marks;

        // Consumer - Print the result
        Consumer<String> printStudent = System.out::println;

        System.out.println("\nSTUDENT DISPLAY");
        students.stream()
                .map(displayStudent)
                .forEach(printStudent);

        
    }
}