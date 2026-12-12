package com.suhail.payment.service;


import com.suhail.payment.model.PaymentTransaction;
import com.suhail.payment.processor.PaymentProcessor;

public class PaymentService {

    private final PaymentProcessor paymentProcessor;
    private final PaymentValidator paymentValidator;
    private final PaymentLogger paymentLogger;

    // DIP: Depends on abstractions rather than
    // directly creating concrete payment processors.
    //
    // Constructor Injection:
    // Dependencies are supplied from outside.
    //
    // SRP: Orchestrates payment processing.
    // Validation and logging are delegated to separate classes.

    public PaymentService(
            PaymentProcessor paymentProcessor,
            PaymentValidator paymentValidator,
            PaymentLogger paymentLogger) {

        this.paymentProcessor = paymentProcessor;
        this.paymentValidator = paymentValidator;
        this.paymentLogger = paymentLogger;
    }

    public void makePayment(PaymentTransaction transaction) {

        // Validate payment
        paymentValidator.validate(transaction);

        try {

            // Polymorphism:
            // Actual implementation depends on injected processor.
            paymentProcessor.process(transaction);

        } catch (RuntimeException exception) {

            System.err.println(
                    "Payment processing failed: "
                            + exception.getMessage());

            throw exception;
        }

        // Log transaction
        paymentLogger.log(transaction);
    }
}