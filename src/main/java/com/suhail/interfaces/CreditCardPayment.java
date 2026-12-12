package com.suhail.interfaces;

public class CreditCardPayment implements PaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("Credit card: " + amount);
    }
}