package com.delivery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class FoodOrderService {
    private DeliveryService deliveryService;
    private NotificationService notificationService;

    @Autowired
    public FoodOrderService(
            @Qualifier("bikeDelivery")
            DeliveryService deliveryService,
            NotificationService notificationService) {

        this.deliveryService = deliveryService;
        this.notificationService = notificationService;
    }

    public void placeOrder(String customerName,
                           String foodName) {

        System.out.println(
                customerName
                        + " ordered "
                        + foodName);

        notificationService.sendNotification(customerName);

        deliveryService.deliver(customerName);
    }

}
