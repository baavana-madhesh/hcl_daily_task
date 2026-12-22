package com.hcl.junit5.strategy;

public class FestivalDiscount implements DiscountStrategy {

    @Override
    public double calculateDiscount(double amount) {
        return amount * 0.20;
    }
}