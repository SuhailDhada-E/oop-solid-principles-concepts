package com.suhail.payment.processor;

import com.suhail.payment.enums.PaymentStatus;
import com.suhail.payment.model.PaymentTransaction;

// SOLID: Open/Closed and Liskov Substitution Principle
// A credit-card implementation can be added without changing existing payment orchestration.
// It safely substitutes for PaymentProcessor wherever that abstraction is used.
public class CreditCardProcessor implements PaymentProcessor {
    @Override
    public void process(PaymentTransaction transaction) {
        // OOP: Polymorphism
        // The same process method behaves differently based on the type of payment processor.

        System.out.println(
                "Processing credit card payment: "
                        + transaction.getAmount());

        // Simulated payment processing
        transaction.setStatus(PaymentStatus.SUCCESS);
    }
}
