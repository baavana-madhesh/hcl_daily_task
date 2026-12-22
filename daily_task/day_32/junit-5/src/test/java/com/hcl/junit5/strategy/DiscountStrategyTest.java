package com.hcl.junit5.strategy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DiscountStrategyTest {

    @Test
    @DisplayName("Regular customer should receive zero discount")
    void testRegularDiscount() {

        DiscountStrategy strategy = new RegularDiscount();

        double result = strategy.calculateDiscount(1000);

        assertEquals(0, result, 0.001);
    }

    @Test
    @DisplayName("Premium customer should receive 10 percent discount")
    void testPremiumDiscount() {

        DiscountStrategy strategy = new PremiumDiscount();

        double result = strategy.calculateDiscount(1000);

        assertEquals(100, result, 0.001);
    }

    @Test
    @DisplayName("Festival offer should receive 20 percent discount")
    void testFestivalDiscount() {

        DiscountStrategy strategy = new FestivalDiscount();

        double result = strategy.calculateDiscount(1000);

        assertEquals(200, result, 0.001);
    }
}