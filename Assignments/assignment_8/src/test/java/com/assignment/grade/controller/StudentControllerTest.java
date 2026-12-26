package com.assignment.grade.controller;

import com.assignment.grade.model.Student;
import com.assignment.grade.service.StudentNotFoundException;
import com.assignment.grade.service.StudentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(StudentController.class)
class StudentControllerTest {
    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService service;

    @Test
    void shouldReturnGradeForStudent() throws Exception {
        when(service.getGrade(7L)).thenReturn("A");

        mockMvc.perform(get("/api/students/7/grade"))
                .andExpect(status().isOk())
                .andExpect(content().contentTypeCompatibleWith(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.grade").value("A"));
    }

    @Test
    void shouldReturnNotFoundWhenStudentDoesNotExist() throws Exception {
        when(service.getGrade(404L)).thenThrow(new StudentNotFoundException(404L));

        mockMvc.perform(get("/api/students/404/grade"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.error").value("Student not found: 404"));
    }

    @Test
    void shouldCreateStudent() throws Exception {
        when(service.addStudent("Maya", 88)).thenReturn(new Student(1L, "Maya", 88));

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"name\":\"Maya\",\"marks\":88}"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Maya"));
    }
}
