package com.guat.smartshop.controller;

import com.guat.smartshop.entity.Order;
import com.guat.smartshop.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderService;

    @GetMapping("/list")
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String status,
                       Model model) {
        List<Order> orders;
        if (keyword != null && !keyword.isEmpty()) {
            orders = orderService.searchByKeyword(keyword);
        } else if (status != null && !status.isEmpty()) {
            orders = orderService.findByStatus(status);
        } else {
            orders = orderService.findAll();
        }
        model.addAttribute("orders", orders);
        model.addAttribute("keyword", keyword);
        model.addAttribute("status", status);
        return "order/list";
    }

    @GetMapping("/add")
    public String addPage(Model model) {
        model.addAttribute("order", new Order());
        return "order/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Order order, RedirectAttributes ra) {
        orderService.save(order);
        ra.addFlashAttribute("success", "订单添加成功！");
        return "redirect:/order/list";
    }

    @GetMapping("/edit/{id}")
    public String editPage(@PathVariable Integer id, Model model) {
        Order order = orderService.findById(id);
        model.addAttribute("order", order);
        return "order/edit";
    }

    @PostMapping("/edit")
    public String edit(@ModelAttribute Order order, RedirectAttributes ra) {
        orderService.updateStatus(order.getId(), order.getStatus());
        ra.addFlashAttribute("success", "订单状态更新成功！");
        return "redirect:/order/list";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id, RedirectAttributes ra) {
        orderService.deleteById(id);
        ra.addFlashAttribute("success", "订单删除成功！");
        return "redirect:/order/list";
    }
}
