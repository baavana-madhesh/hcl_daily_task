package com.example.assignment10.notification;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final EmailSender emailSender;
    public NotificationService(EmailSender emailSender) { this.emailSender = emailSender; }
    public void sendWelcomeNotification(String email, String name) {
        emailSender.send(email, "Welcome!", "Hello " + name + ", your account is ready.");
    }
}
