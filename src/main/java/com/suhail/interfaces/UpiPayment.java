package com.suhail.interfaces;

public class UpiPayment implements PaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("UPI: " + amount);
    }
}