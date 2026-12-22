package com.hcl.junit5;

import com.hcl.junit5.strategy.PremiumDiscount;
import com.hcl.junit5.strategy.RegularDiscount;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CheckoutServiceTest {

    private CheckoutService checkoutService;

    @BeforeEach
    void setUp() {
        checkoutService = new CheckoutService();
    }

    @Test
    @DisplayName("Should calculate final amount with premium discount")
    void shouldApplyPremiumDiscount() {

        double result = checkoutService.calculateFinalAmount(
                1000, new PremiumDiscount());

        assertEquals(900, result, 0.001);
    }

    @Test
    @DisplayName("Should calculate final amount without regular discount")
    void shouldApplyRegularDiscount() {

        double result = checkoutService.calculateFinalAmount(
                1000, new RegularDiscount());

        assertEquals(1000, result, 0.001);
    }

    @Test
    @DisplayName("Should reject zero purchase amount")
    void shouldRejectZeroAmount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> checkoutService.calculateFinalAmount(
                        0, new PremiumDiscount())
        );
    }

    @Test
    @DisplayName("Should reject negative purchase amount")
    void shouldRejectNegativeAmount() {

        assertThrows(
                IllegalArgumentException.class,
                () -> checkoutService.calculateFinalAmount(
                        -100, new PremiumDiscount())
        );
    }

    @Test
    @DisplayName("Should reject null discount strategy")
    void shouldRejectNullStrategy() {

        assertThrows(
                IllegalArgumentException.class,
                () -> checkoutService.calculateFinalAmount(1000, null)
        );
    }
}