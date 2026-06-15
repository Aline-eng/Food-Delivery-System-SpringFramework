package com.delivery;

import org.springframework.stereotype.Component;

@Component("carDelivery")
public class CarDelivery implements DeliveryService {
    @Override
    public void deliver(String customerName) {
        System.out.println("Car Delivery: Delivery to " + customerName);
    }
}
