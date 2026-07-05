package com.guat.smartshop.service.impl;

import com.guat.smartshop.entity.Order;
import com.guat.smartshop.mapper.OrderMapper;
import com.guat.smartshop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderMapper orderMapper;

    @Override
    public List<Order> findAll() { return orderMapper.findAll(); }
    @Override
    public Order findById(Integer id) { return orderMapper.findById(id); }
    @Override
    public List<Order> searchByKeyword(String keyword) { return orderMapper.searchByKeyword(keyword); }
    @Override
    public List<Order> findByStatus(String status) { return orderMapper.findByStatus(status); }
    @Override
    @Transactional
    public void save(Order order) { orderMapper.insert(order); }
    @Override
    @Transactional
    public void updateStatus(Integer id, String status) { orderMapper.updateStatus(id, status); }
    @Override
    @Transactional
    public void deleteById(Integer id) { orderMapper.deleteById(id); }
    @Override
    public int count() { return orderMapper.count(); }
    @Override
    public int countByStatus(String status) { return orderMapper.countByStatus(status); }
    @Override
    public Double sumCompletedAmount() { return orderMapper.sumCompletedAmount(); }
    @Override
    public Double avgOrderAmount() { return orderMapper.avgOrderAmount(); }
}
