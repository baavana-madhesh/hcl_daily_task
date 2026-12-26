package com.assignment.grade.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class GradeCalculatorTest {
    private final GradeCalculator calculator = new GradeCalculator();

    @ParameterizedTest
    @CsvSource({
            "0, F",
            "49, F",
            "50, B",
            "74, B",
            "75, A",
            "100, A"
    })
    void shouldReturnExpectedGradeForBoundaryMarks(int marks, String expectedGrade) {
        assertEquals(expectedGrade, calculator.calculateGrade(marks));
    }

    @Test
    void shouldRejectMarksBelowZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrade(-1));
    }

    @Test
    void shouldRejectMarksAboveOneHundred() {
        assertThrows(IllegalArgumentException.class, () -> calculator.calculateGrade(101));
    }
}
