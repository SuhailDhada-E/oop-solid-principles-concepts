package com.suhail;


public class PoorNotificationService {

    public void sendEmail(String message) {
        System.out.println("Sending Email: " + message);
    }

    public void sendSMS(String message) {
        System.out.println("Sending SMS: " + message);
    }

    public void sendWhatsApp(String message) {
        System.out.println("Sending WhatsApp: " + message);
    }
}
