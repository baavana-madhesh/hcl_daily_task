package com.hcl.student_management.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hcl.student_management.dto.StudentRequest;
import com.hcl.student_management.dto.StudentResponse;
import com.hcl.student_management.dto.StudentPatchRequest;
import com.hcl.student_management.entity.Student;
import com.hcl.student_management.repository.StudentRepository;
import com.hcl.student_management.exception.ResourceNotFoundException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    private StudentResponse convertToResponse(Student student) {
        return new StudentResponse(
                student.getId(),
                student.getName(),
                student.getEmail(),
                student.getDepartment(),
                student.getAge()
        );
    }

    private Student convertToEntity(StudentRequest request) {
        Student student = new Student();
        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDepartment(request.getDepartment());
        student.setAge(request.getAge());
        return student;
    }

    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    public StudentResponse getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));

        return convertToResponse(student);
    }

    public StudentResponse createStudent(StudentRequest request) {
        Student student = convertToEntity(request);
        Student savedStudent = studentRepository.save(student);
        return convertToResponse(savedStudent);
    }

    public StudentResponse updateStudent(Long id, StudentRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));

        student.setName(request.getName());
        student.setEmail(request.getEmail());
        student.setDepartment(request.getDepartment());
        student.setAge(request.getAge());

        return convertToResponse(studentRepository.save(student));
    }

    public StudentResponse patchStudent(Long id, StudentPatchRequest request) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));

        if (request.getName() != null) {
            student.setName(request.getName());
        }

        if (request.getEmail() != null) {
            student.setEmail(request.getEmail());
        }

        if (request.getDepartment() != null) {
            student.setDepartment(request.getDepartment());
        }

        if (request.getAge() != null) {
            student.setAge(request.getAge());
        }

        return convertToResponse(studentRepository.save(student));
    }

    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found with ID: " + id));

        studentRepository.delete(student);
    }
}