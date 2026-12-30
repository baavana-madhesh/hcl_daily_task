package com.example.assignment10.service;

import com.example.assignment10.model.User;
import com.example.assignment10.notification.EmailSender;
import com.example.assignment10.repository.UserRepository;
import com.example.assignment10.validation.UserValidation;
import org.springframework.stereotype.Service;

@Service
public class UserRegistrationService {
    private final UserValidation validator;
    private final UserRepository userRepository;
    private final EmailSender emailSender;
    public UserRegistrationService(UserValidation validator, UserRepository userRepository, EmailSender emailSender) {
        this.validator = validator; this.userRepository = userRepository; this.emailSender = emailSender;
    }
    public User register(User user) {
        validator.validate(user);
        if (userRepository.findByEmail(user.email()).isPresent()) throw new IllegalArgumentException("Email is already registered");
        User saved = userRepository.save(user);
        emailSender.send(saved.email(), "Welcome!", "Hello " + saved.name() + ", welcome to our application.");
        return saved;
    }
}
