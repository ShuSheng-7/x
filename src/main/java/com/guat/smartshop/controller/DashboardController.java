package com.guat.smartshop.controller;

import com.guat.smartshop.entity.DashboardStats;
import com.guat.smartshop.entity.OperationLog;
import com.guat.smartshop.entity.Order;
import com.guat.smartshop.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class DashboardController {

    @Autowired
    private ProductService productService;
    @Autowired
    private CategoryService categoryService;
    @Autowired
    private OrderService orderService;
    @Autowired
    private OperationLogService operationLogService;

    @GetMapping("/welcome")
    public String welcome(Model model) {
        DashboardStats stats = new DashboardStats();
        stats.setProductCount(productService.findAllWithCategory().size());
        stats.setCategoryCount(categoryService.findAll().size());
        stats.setOrderCount(orderService.count());
        stats.setAvgPrice(orderService.avgOrderAmount());
        stats.setLogCount(operationLogService.count());
        stats.setTotalAmount(orderService.sumCompletedAmount());

        // 最近5条订单
        List<Order> recentOrders = orderService.findAll().stream().limit(5).toList();
        // 最近5条日志
        List<OperationLog> recentLogs = operationLogService.findAll().stream().limit(5).toList();

        model.addAttribute("stats", stats);
        model.addAttribute("recentOrders", recentOrders);
        model.addAttribute("recentLogs", recentLogs);
        return "welcome";
    }
}
