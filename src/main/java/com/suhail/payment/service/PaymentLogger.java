package com.suhail.payment.service;


import com.suhail.payment.model.PaymentTransaction;

public class PaymentLogger {

    // SRP: Logging is separated from payment processing.

    public void log(PaymentTransaction transaction) {

        System.out.println(
                "Transaction ID: "
                        + transaction.getTransactionId());

        System.out.println(
                "Payment Method: "
                        + transaction.getPaymentMethod());

        System.out.println(
                "Amount: "
                        + transaction.getAmount());

        System.out.println(
                "Status: "
                        + transaction.getStatus());
    }
}
