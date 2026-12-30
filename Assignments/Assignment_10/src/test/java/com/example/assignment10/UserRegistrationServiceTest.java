package com.example.assignment10;

import com.example.assignment10.model.User;
import com.example.assignment10.notification.EmailSender;
import com.example.assignment10.repository.UserRepository;
import com.example.assignment10.service.UserRegistrationService;
import com.example.assignment10.validation.UserValidation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserRegistrationServiceTest {
    private UserValidation validator;
    private UserRepository repository;
    private EmailSender emailSender;
    private UserRegistrationService service;
    @BeforeEach void setUp() {
        validator = mock(UserValidation.class); repository = mock(UserRepository.class); emailSender = mock(EmailSender.class);
        service = new UserRegistrationService(validator, repository, emailSender);
    }
    @Test void registersUserAndSendsWelcomeEmail() {
        User user = new User("Asha", "asha@example.com");
        when(repository.findByEmail(user.email())).thenReturn(Optional.empty());
        when(repository.save(user)).thenReturn(user);
        assertEquals(user, service.register(user));
        verify(validator).validate(user); verify(repository).save(user);
        verify(emailSender).send(user.email(), "Welcome!", "Hello Asha, welcome to our application.");
    }
    @Test void validationFailureStopsPersistenceAndEmail() {
        User invalid = new User("", "bad");
        doThrow(new IllegalArgumentException("Invalid user")).when(validator).validate(invalid);
        assertThrows(IllegalArgumentException.class, () -> service.register(invalid));
        verify(repository, never()).save(any()); verify(emailSender, never()).send(anyString(), anyString(), anyString());
    }
    @Test void rejectsDuplicateEmail() {
        User user = new User("Asha", "asha@example.com");
        when(repository.findByEmail(user.email())).thenReturn(Optional.of(user));
        assertThrows(IllegalArgumentException.class, () -> service.register(user));
        verify(repository, never()).save(any()); verifyNoInteractions(emailSender);
    }
}
