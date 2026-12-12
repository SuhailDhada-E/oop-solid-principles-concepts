package com.suhail.srp;

public class MainSRP {


    public static void main(String[] args) {

        NotificationSender sender =
                new EmailNotification();

        NotificationService service =
                new NotificationService(sender);

        service.notify("Employee created successfully");
    }
}
