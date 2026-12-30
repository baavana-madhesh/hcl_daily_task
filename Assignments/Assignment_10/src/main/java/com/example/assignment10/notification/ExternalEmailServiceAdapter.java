package com.example.assignment10.notification;

import org.springframework.stereotype.Component;

/** Adapter translates the application's EmailSender contract to the provider's API. */
@Component
public class ExternalEmailServiceAdapter implements EmailSender {
    private final ExternalEmailService externalEmailService;
    public ExternalEmailServiceAdapter(ExternalEmailService externalEmailService) {
        this.externalEmailService = externalEmailService;
    }
    @Override public void send(String recipient, String subject, String message) {
        externalEmailService.deliverMessage(recipient, subject, message);
    }
}
