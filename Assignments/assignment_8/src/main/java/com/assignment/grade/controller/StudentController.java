package com.assignment.grade.controller;

import com.assignment.grade.model.Student;
import com.assignment.grade.service.StudentNotFoundException;
import com.assignment.grade.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Student create(@RequestBody CreateStudentRequest request) {
        return service.addStudent(request.name(), request.marks());
    }

    @GetMapping("/{id}/grade")
    public Map<String, String> getGrade(@PathVariable Long id) {
        return Map.of("grade", service.getGrade(id));
    }

    @GetMapping
    public List<Student> getAll() {
        return service.getAllStudents();
    }

    @ExceptionHandler(StudentNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, String> handleNotFound(StudentNotFoundException exception) {
        return Map.of("error", exception.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleBadRequest(IllegalArgumentException exception) {
        return Map.of("error", exception.getMessage());
    }

    public record CreateStudentRequest(String name, int marks) {
    }
}
