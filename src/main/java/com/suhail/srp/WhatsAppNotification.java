package com.suhail.srp;

public class WhatsAppNotification implements NotificationSender {
    @Override
    public void send(String message) {
        System.out.println("Sending WhatsApp: " + message);
    }
}
