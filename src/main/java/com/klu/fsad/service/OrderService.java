package com.klu.fsad.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.fsad.model.Order;
import com.klu.fsad.repository.OrderRepository;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    public Order addOrder(Order order) {
        if (order.getOrderId() == null) {
            throw new RuntimeException("Order ID must not be null");
        }
        return repo.save(order);
    }

    public List<Order> getAllOrders() {
        return repo.findAll();
    }
}