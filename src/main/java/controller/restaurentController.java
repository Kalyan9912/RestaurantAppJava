package com.company.restaurant.controller;

import com.company.restaurant.model.Order;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class RestaurantController {

    private List<Order> orders = new ArrayList<>();

    @GetMapping("/menu")
    public List<String> getMenu() {
        List<String> menu = new ArrayList<>();
        menu.add("Pizza - $10");
        menu.add("Burger - $5");
        menu.add("Pasta - $8");
        return menu;
    }

    @PostMapping("/order")
    public String placeOrder(@RequestBody Order order) {
        orders.add(order);
        return "Order received for: " + order.getItem();
    }

    @GetMapping("/orders")
    public List<Order> getOrders() {
        return orders;
    }
}

