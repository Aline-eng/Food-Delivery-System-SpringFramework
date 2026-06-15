package com.delivery;

import org.springframework.stereotype.Component;

@Component
public class NotificationService {
    public void sendNotification(String customerName) {
        System.out.println("Notification sent to " + customerName + ": Your order is on the way.");
    }
}
