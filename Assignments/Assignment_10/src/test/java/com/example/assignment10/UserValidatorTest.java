package com.example.assignment10;

import com.example.assignment10.model.User;
import com.example.assignment10.validation.UserValidator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserValidatorTest {
    private final UserValidator validator = new UserValidator();

    @Test void acceptsValidUser() {
        assertDoesNotThrow(() -> validator.validate(new User("Asha", "asha@example.com")));
    }

    @Test void rejectsBlankNameAndInvalidEmail() {
        assertThrows(IllegalArgumentException.class, () -> validator.validate(new User(" ", "asha@example.com")));
        assertThrows(IllegalArgumentException.class, () -> validator.validate(new User("Asha", "not-an-email")));
    }
}
