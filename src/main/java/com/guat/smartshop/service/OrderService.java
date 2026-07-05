package com.guat.smartshop.service;

import com.guat.smartshop.entity.Order;
import java.util.List;

public interface OrderService {
    List<Order> findAll();
    Order findById(Integer id);
    List<Order> searchByKeyword(String keyword);
    List<Order> findByStatus(String status);
    void save(Order order);
    void updateStatus(Integer id, String status);
    void deleteById(Integer id);
    int count();
    int countByStatus(String status);
    Double sumCompletedAmount();
    Double avgOrderAmount();
}
