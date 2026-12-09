package com.quickbite.payment;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PaymentServiceTest {

    private final PaymentService paymentService = new PaymentService();

    @Test
    void calculateTotal_returnsExpectedSum() {
        double total = paymentService.calculateTotal(100_000, 15_000, 10_000);
        assertEquals(105_000, total);
    }

    @Test
    void calculateTotal_neverReturnsNegative() {
        double total = paymentService.calculateTotal(20_000, 5_000, 50_000);
        assertEquals(0.0, total);
    }

    @Test
    void calculateTotal_throwsOnNegativeInput() {
        assertThrows(IllegalArgumentException.class,
                () -> paymentService.calculateTotal(-1, 5_000, 0));
    }
}
