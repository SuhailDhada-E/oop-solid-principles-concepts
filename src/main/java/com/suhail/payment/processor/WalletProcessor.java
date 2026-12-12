package com.suhail.payment.processor;

import com.suhail.payment.enums.PaymentStatus;
import com.suhail.payment.model.PaymentTransaction;

// SOLID: Open/Closed and Liskov Substitution Principle
// Wallet processing is isolated in this implementation and remains substitutable for PaymentProcessor.
public class WalletProcessor implements PaymentProcessor {
    @Override
    public void process(PaymentTransaction transaction) {
        System.out.println(
                "Processing wallet payment: "
                        + transaction.getAmount());

        // Simulated payment processing
        transaction.setStatus(PaymentStatus.SUCCESS);
    }
}
