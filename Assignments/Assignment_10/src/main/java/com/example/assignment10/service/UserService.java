package com.example.assignment10.service;

import com.example.assignment10.model.User;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Intentionally poor example: validation, persistence and email are mixed together. */
public class UserService {
    private final Map<String, User> database = new ConcurrentHashMap<>();
    public User register(String name, String email) {
        if (name == null || name.isBlank() || email == null || !email.contains("@")) throw new IllegalArgumentException("Invalid user");
        User user = new User(name, email);
        database.put(email, user);
        System.out.println("Sending welcome email to " + email);
        return user;
    }
}
