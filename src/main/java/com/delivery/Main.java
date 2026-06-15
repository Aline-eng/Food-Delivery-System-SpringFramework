package com.delivery;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        ApplicationContext context =
                new AnnotationConfigApplicationContext(
                        AppConfig.class);

        FoodOrderService service =
                context.getBean(FoodOrderService.class);

        FoodOrder order =
                context.getBean(FoodOrder.class);

        service.placeOrder(
                order.getCustomerName(),
                order.getFoodName());

    }
}