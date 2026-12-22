
package com.hcl.junit5;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class FeeCalculatorTest {

    private FeeCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new FeeCalculator();
    }

    @ParameterizedTest
    @DisplayName("Should calculate fees correctly")
    @CsvSource({
            "100, 105",
            "200, 210",
            "500, 525",
            "999, 1048.95",
            "1000, 1050",
            "1001, 1101.1",
            "1500, 1650",
            "2000, 2200",
            "5000, 5500"
    })
    void shouldCalculateFee(double amount, double expected) {

        double actual = calculator.calculateFee(amount);

        assertEquals(expected, actual, 0.001);
    }

    @ParameterizedTest
    @DisplayName("Should reject invalid amounts")
    @CsvSource({
            "0",
            "-1",
            "-100",
            "-500"
    })
    void shouldThrowExceptionForInvalidAmount(double amount) {

        assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(amount)
        );
    }

    @Test
    @DisplayName("Should calculate correct fee at boundary")
    void shouldCalculateFeeAtBoundary() {

        double result = calculator.calculateFee(1000);

        assertAll(
                () -> assertEquals(1050, result, 0.001),
                () -> assertTrue(result > 1000)
        );
    }
}
