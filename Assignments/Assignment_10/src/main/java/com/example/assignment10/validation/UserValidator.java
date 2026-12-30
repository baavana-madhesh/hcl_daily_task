package com.example.assignment10.validation;

import com.example.assignment10.model.User;
import org.springframework.stereotype.Component;

@Component
public class UserValidator implements UserValidation {
    @Override
    public void validate(User user) {
        if (user == null) throw new IllegalArgumentException("User must not be null");
        if (user.name() == null || user.name().isBlank()) throw new IllegalArgumentException("Name is required");
        if (user.email() == null || !user.email().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("A valid email address is required");
        }
    }
}
