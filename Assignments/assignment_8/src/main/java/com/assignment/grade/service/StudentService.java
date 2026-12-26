package com.assignment.grade.service;

import com.assignment.grade.model.Student;
import com.assignment.grade.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;
    private final GradeCalculator gradeCalculator;

    public StudentService(StudentRepository repository, GradeCalculator gradeCalculator) {
        this.repository = repository;
        this.gradeCalculator = gradeCalculator;
    }

    public Student addStudent(String name, int marks) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        String grade = gradeCalculator.calculateGrade(marks);
        // Grade is calculated to validate marks; the API response exposes it separately.
        Student student = new Student(name.trim(), marks);
        return repository.save(student);
    }

    public String getGrade(Long studentId) {
        Student student = repository.findById(studentId)
                .orElseThrow(() -> new StudentNotFoundException(studentId));
        return gradeCalculator.calculateGrade(student.getMarks());
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }
}
