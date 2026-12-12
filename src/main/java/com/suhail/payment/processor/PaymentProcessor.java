package com.suhail.payment.processor;

import com.suhail.payment.model.PaymentTransaction;

public interface PaymentProcessor {

    // OOP: Abstraction
    // Exposes what a payment processor does,
    // without exposing how it processes payment.

    void process(PaymentTransaction transaction);

}