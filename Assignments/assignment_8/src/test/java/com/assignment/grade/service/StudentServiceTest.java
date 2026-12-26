package com.assignment.grade.service;

import com.assignment.grade.model.Student;
import com.assignment.grade.repository.StudentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock
    private StudentRepository repository;

    @InjectMocks
    private StudentService service;

    private final GradeCalculator calculator = new GradeCalculator();

    @Test
    void shouldSaveStudentWhenInputIsValid() {
        Student saved = new Student(1L, "Anu", 82);
        when(repository.save(any(Student.class))).thenReturn(saved);

        Student result = service.addStudent(" Anu ", 82);

        assertEquals(1L, result.getId());
        assertEquals("Anu", result.getName());
        verify(repository).save(argThat(student ->
                student.getName().equals("Anu") && student.getMarks() == 82));
    }

    @Test
    void shouldNotSaveStudentWhenNameIsBlank() {
        assertThrows(IllegalArgumentException.class, () -> service.addStudent(" ", 80));
        verify(repository, never()).save(any(Student.class));
    }

    @Test
    void shouldReturnGradeForExistingStudent() {
        when(repository.findById(5L)).thenReturn(Optional.of(new Student(5L, "Ravi", 75)));

        assertEquals("A", service.getGrade(5L));
        verify(repository).findById(5L);
    }

    @Test
    void shouldThrowWhenStudentDoesNotExist() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(StudentNotFoundException.class, () -> service.getGrade(99L));
        verify(repository).findById(99L);
    }
}
