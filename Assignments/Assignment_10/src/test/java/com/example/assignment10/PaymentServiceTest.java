package com.example.assignment10;

import com.example.assignment10.payment.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PaymentServiceTest {
    @Test void selectsUpiStrategyAndVerifiesInteraction() {
        PaymentStrategy upi = mock(PaymentStrategy.class); when(upi.method()).thenReturn("UPI");
        when(upi.pay(new BigDecimal("100"))).thenReturn("UPI success");
        PaymentService service = new PaymentService(List.of(upi));
        assertEquals("UPI success", service.pay("upi", new BigDecimal("100")));
        verify(upi).pay(new BigDecimal("100"));
    }
    @Test void supportsBothRealPaymentStrategies() {
        PaymentService service = new PaymentService(List.of(new UpiPaymentStrategy(), new CardPaymentStrategy()));
        assertTrue(service.pay("UPI", new BigDecimal("50")).contains("UPI"));
        assertTrue(service.pay("CARD", new BigDecimal("75")).contains("Card"));
    }
    @Test void rejectsUnsupportedPaymentMethod() {
        PaymentService service = new PaymentService(List.of(new UpiPaymentStrategy()));
        assertThrows(IllegalArgumentException.class, () -> service.pay("WALLET", new BigDecimal("20")));
    }
}
