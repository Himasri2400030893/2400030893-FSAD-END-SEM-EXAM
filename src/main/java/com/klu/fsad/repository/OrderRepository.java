package com.klu.fsad.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.klu.fsad.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}