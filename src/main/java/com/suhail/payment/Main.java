package com.suhail.payment;


import com.suhail.payment.model.PaymentTransaction;
import com.suhail.payment.processor.CreditCardProcessor;
import com.suhail.payment.processor.PaymentProcessor;
import com.suhail.payment.service.PaymentLogger;
import com.suhail.payment.service.PaymentService;
import com.suhail.payment.service.PaymentValidator;

import java.math.BigDecimal;

// Composition Root and Dependency Inversion
// Main creates concrete objects and supplies them to PaymentService.
// Payment orchestration itself depends on abstractions, not concrete implementations.
public class Main {

    public static void main(String[] args) {

        // Create dependencies
        PaymentProcessor processor =
                new CreditCardProcessor();

        PaymentValidator validator =
                new PaymentValidator();

        PaymentLogger logger =
                new PaymentLogger();

        // Constructor injection
        PaymentService paymentService =
                new PaymentService(
                        processor,
                        validator,
                        logger);

        // Create transaction
        PaymentTransaction transaction =
                new PaymentTransaction(
                        "TXN1001",
                        "CREDIT_CARD",
                        new BigDecimal("1500.00"));

        // Process payment
        paymentService.makePayment(transaction);
    }
}