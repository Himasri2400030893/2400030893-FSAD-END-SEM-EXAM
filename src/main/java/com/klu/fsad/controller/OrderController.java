package com.klu.fsad.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klu.fsad.model.Order;
import com.klu.fsad.service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    private OrderService service;

    @PostMapping("/add")
    public Order addOrder(@RequestBody Order order) {
        return service.addOrder(order);
    }

    @GetMapping("/all")
    public List<Order> getOrders() {
        return service.getAllOrders();
    }
}