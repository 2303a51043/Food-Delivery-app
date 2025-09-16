package com.foodapp.model;

public class Order {
    private int id;
    private DeliveryStrategy deliveryStrategy;

    public Order(int id) { this.id = id; }
    public int getId() { return id; }
    public void setDeliveryStrategy(DeliveryStrategy strategy) { this.deliveryStrategy = strategy; }
    public double getDeliveryFee() { return deliveryStrategy.calculateFee(); }
}