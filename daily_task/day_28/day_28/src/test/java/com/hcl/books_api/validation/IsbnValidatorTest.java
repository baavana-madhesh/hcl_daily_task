package com.hcl.books_api.validation;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class IsbnValidatorTest {
    private final IsbnValidator validator = new IsbnValidator();

    @Test
    void acceptsValidIsbn13() {
        assertTrue(validator.isValid("9780134685991", null));
    }

    @Test
    void rejectsInvalidIsbn() {
        assertFalse(validator.isValid("1234567890123", null));
    }

    @Test
    void acceptsValidIsbn10() {
        assertTrue(validator.isValid("0306406152", null));
    }
}
