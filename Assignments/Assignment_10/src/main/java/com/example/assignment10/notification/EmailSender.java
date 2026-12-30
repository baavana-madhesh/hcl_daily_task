package com.example.assignment10.notification;

public interface EmailSender {
    void send(String recipient, String subject, String message);
}
