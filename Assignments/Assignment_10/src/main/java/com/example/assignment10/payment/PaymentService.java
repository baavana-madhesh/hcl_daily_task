package com.example.assignment10.payment;

import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
public class PaymentService {
    private final Map<String, PaymentStrategy> strategies;
    public PaymentService(List<PaymentStrategy> strategies) {
        this.strategies = strategies.stream().collect(Collectors.toUnmodifiableMap(
                strategy -> strategy.method().toUpperCase(Locale.ROOT), Function.identity()));
    }
    public String pay(String method, BigDecimal amount) {
        if (method == null || method.isBlank()) throw new IllegalArgumentException("Payment method is required");
        if (amount == null || amount.signum() <= 0) throw new IllegalArgumentException("Amount must be greater than zero");
        PaymentStrategy strategy = strategies.get(method.toUpperCase(Locale.ROOT));
        if (strategy == null) throw new IllegalArgumentException("Unsupported payment method: " + method);
        return strategy.pay(amount);
    }
}
