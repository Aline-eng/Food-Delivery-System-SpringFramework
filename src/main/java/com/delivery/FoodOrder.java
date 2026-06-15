package com.delivery;

public class FoodOrder {
    private String customerName;
    private String foodName;

    public FoodOrder(String customerName, String foodName) {
        this.customerName = customerName;
        this.foodName = foodName;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getFoodName() {
        return foodName;
    }
}
