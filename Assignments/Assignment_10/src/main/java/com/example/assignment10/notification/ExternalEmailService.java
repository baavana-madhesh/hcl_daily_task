package com.example.assignment10.notification;

import org.springframework.stereotype.Component;

@Component
public class ExternalEmailService {
    public void deliverMessage(String destination, String title, String body) {
        System.out.printf("[External provider] Delivered '%s' to %s: %s%n", title, destination, body);
    }
}
