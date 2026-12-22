package com.hcl.junit5.strategy;

public class RegularDiscount implements DiscountStrategy {

    @Override
    public double calculateDiscount(double amount) {
        return 0;
    }
}