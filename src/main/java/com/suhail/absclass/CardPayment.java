package com.suhail.absclass;

public class CardPayment extends BasePayment {

    public CardPayment(String transactionId) {
        super(transactionId);
    }

    @Override
    public void processPayment(double amount) {
        logTransaction();
        System.out.println("Processing card payment");
    }
}