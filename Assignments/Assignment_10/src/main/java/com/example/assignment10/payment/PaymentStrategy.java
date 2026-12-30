package com.example.assignment10.payment;

import java.math.BigDecimal;

public interface PaymentStrategy {
    String method();
    String pay(BigDecimal amount);
}
