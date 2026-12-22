package com.hcl.junit5;

import com.hcl.junit5.strategy.DiscountStrategy;

public class CheckoutService {

    public double calculateFinalAmount(
            double amount,
            DiscountStrategy strategy) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                    "Amount must be greater than zero");
        }

        if (strategy == null) {
            throw new IllegalArgumentException(
                    "Discount strategy cannot be null");
        }

        double discount = strategy.calculateDiscount(amount);

        if (discount < 0 || discount > amount) {
            throw new IllegalArgumentException(
                    "Invalid discount amount");
        }

        return amount - discount;
    }
}