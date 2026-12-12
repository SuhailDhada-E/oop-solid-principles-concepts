package com.suhail.payment.service;

import com.suhail.payment.model.PaymentTransaction;

import java.math.BigDecimal;

public class PaymentValidator {
    // SRP: This class has only one responsibility:
    // validating payment information.

    public void validate(PaymentTransaction transaction) {

        if (transaction.getAmount() == null ||
                transaction.getAmount()
                        .compareTo(BigDecimal.ZERO) <= 0) {

            throw new IllegalArgumentException(
                    "Payment amount must be greater than zero");
        }

        if (transaction.getPaymentMethod() == null ||
                transaction.getPaymentMethod().isBlank()) {

            throw new IllegalArgumentException(
                    "Payment method is required");
        }
    }
}