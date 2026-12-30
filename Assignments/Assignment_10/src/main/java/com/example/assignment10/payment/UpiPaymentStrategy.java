package com.example.assignment10.payment;

import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class UpiPaymentStrategy implements PaymentStrategy {
    @Override public String method() { return "UPI"; }
    @Override public String pay(BigDecimal amount) { return "Paid ₹" + amount + " using UPI"; }
}
