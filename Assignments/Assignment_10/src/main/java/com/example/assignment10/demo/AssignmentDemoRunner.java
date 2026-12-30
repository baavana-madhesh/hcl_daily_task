package com.example.assignment10.demo;

import com.example.assignment10.builder.UserProfile;
import com.example.assignment10.factory.ReportFactory;
import com.example.assignment10.model.User;
import com.example.assignment10.payment.PaymentService;
import com.example.assignment10.service.UserRegistrationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class AssignmentDemoRunner implements CommandLineRunner {
    private final UserRegistrationService registrationService;
    private final PaymentService paymentService;
    public AssignmentDemoRunner(UserRegistrationService registrationService, PaymentService paymentService) {
        this.registrationService = registrationService; this.paymentService = paymentService;
    }
    @Override public void run(String... args) {
        System.out.println("\n=== Assignment 10: SOLID and Design Patterns demo ===");
        registrationService.register(new User("Asha", "asha@example.com"));
        try { registrationService.register(new User("", "wrong-email")); }
        catch (IllegalArgumentException ex) { System.out.println("Validation failed as expected: " + ex.getMessage()); }
        System.out.println(paymentService.pay("UPI", new BigDecimal("250.00")));
        System.out.println(paymentService.pay("CARD", new BigDecimal("500.00")));
        System.out.println(ReportFactory.create("PDF").generate("Monthly sales"));
        UserProfile profile = UserProfile.builder("Asha", "asha@example.com").city("Chennai").phone("9876543210").build();
        System.out.println("Built profile for " + profile.getName() + " from " + profile.getCity());
        System.out.println("=== Demo complete ===\n");
    }
}
