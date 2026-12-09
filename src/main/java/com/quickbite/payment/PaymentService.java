package com.quickbite.payment;

import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    /**
     * Calculates total payment amount including delivery fee and discount.
     */
    public double calculateTotal(double subtotal, double deliveryFee, double discount) {
        if (subtotal < 0 || deliveryFee < 0 || discount < 0) {
            throw new IllegalArgumentException("Amounts must be non-negative");
        }
        return Math.max(0.0, subtotal + deliveryFee - discount);
    }
}
