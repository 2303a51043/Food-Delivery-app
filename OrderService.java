package com.foodapp.model;

public class OrderService {
    public void placeOrder(Order order) {
        System.out.println("Placing order " + order.getId());
    }
    public void cancelOrder(Order order) {
        System.out.println("Cancelling order " + order.getId());
    }
}