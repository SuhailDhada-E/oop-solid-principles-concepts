package com.suhail.payment.model;

import com.suhail.payment.enums.PaymentStatus;

import java.math.BigDecimal;

public class PaymentTransaction {

    private final String transactionId;
    private final String paymentMethod;
    private final BigDecimal amount;

    private PaymentStatus status;

    // OOP: Encapsulation
    // Fields are private and accessed through methods.

    public PaymentTransaction(
            String transactionId,
            String paymentMethod,
            BigDecimal amount) {

        this.transactionId = transactionId;
        this.paymentMethod = paymentMethod;
        this.amount = amount;
        this.status = PaymentStatus.PENDING;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentStatus status) {
        this.status = status;
    }
}