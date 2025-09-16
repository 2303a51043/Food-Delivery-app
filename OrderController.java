package com.foodapp.controller;

import org.springframework.web.bind.annotation.*;
import com.foodapp.model.*;

@RestController
@RequestMapping("/orders")
@CrossOrigin(origins = "*")
public class OrderController {
    private OrderService service = new OrderService();
    private Order currentOrder;

    @PostMapping("/place")
    public String placeOrder(@RequestParam String type) {
        currentOrder = new Order(101);

        if (type.equalsIgnoreCase("standard"))
            currentOrder.setDeliveryStrategy(new StandardDelivery());
        else if (type.equalsIgnoreCase("express"))
            currentOrder.setDeliveryStrategy(new ExpressDelivery());
        else
            currentOrder.setDeliveryStrategy(new FreeDelivery());

        service.placeOrder(currentOrder);
        return "Order placed with " + type + " delivery. Fee: " + currentOrder.getDeliveryFee();
    }

    @PostMapping("/cancel")
    public String cancelOrder() {
        if (currentOrder == null) return "No active order.";
        service.cancelOrder(currentOrder);
        return "Order " + currentOrder.getId() + " cancelled.";
    }

    @GetMapping("/track")
    public String trackOrder() {
        if (currentOrder == null) return "No active order.";
        return "Tracking Order " + currentOrder.getId() + " → Out for delivery.";
    }
}