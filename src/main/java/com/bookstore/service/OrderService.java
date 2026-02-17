package com.bookstore.service;

import com.bookstore.entity.Order;
import com.bookstore.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    private OrderRepository repo;

    public Order placeOrder(Order order) {
        order.setStatus("Pending");
        return repo.save(order);
    }

    public Order updateStatus(Long id, String status) {
        Order order = repo.findById(id).orElseThrow();
        order.setStatus(status);
        return repo.save(order);
    }
}
