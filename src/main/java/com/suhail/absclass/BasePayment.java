package com.suhail.absclass;

public abstract class BasePayment {

    protected String transactionId;

    public BasePayment(String transactionId) {
        this.transactionId = transactionId;
    }

    public void logTransaction() {
        System.out.println("Transaction: " + transactionId);
    }

    public abstract void processPayment(double amount);
}