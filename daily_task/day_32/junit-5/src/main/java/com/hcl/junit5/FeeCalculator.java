package com.hcl.junit5;

public class FeeCalculator {

    public double calculateFee(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero"
            );
        }

        if (amount <= 1000) {
            return amount + (amount * 0.05);
        }

        return amount + (amount * 0.10);
    }
}