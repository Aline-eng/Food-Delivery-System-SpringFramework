package com.delivery;

import org.springframework.stereotype.Component;

@Component("bikeDelivery")
public class BikeDelivery implements DeliveryService {
    @Override
    public void deliver(String customerName) {
        System.out.println("Bike Delivery: Delivery food to " + customerName);
    }
}
