package com.guat.smartshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器
 * - iframe 后台首页框架
 * 注意：/welcome 路由已迁移至 DashboardController，提供真实统计数据
 */
@Controller
public class IndexController {

    /**
     * 后台首页 - iframe 外层框架
     */
    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("title", "智慧商品信息管理系统");
        return "index";
    }

    /**
     * 根路径重定向
     */
    @GetMapping("/")
    public String root() {
        return "redirect:/index";
    }
}
