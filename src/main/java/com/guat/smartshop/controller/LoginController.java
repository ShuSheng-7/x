package com.guat.smartshop.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 登录控制器
 * - 自定义登录页面
 * - 登录相关页面跳转
 */
@Controller
public class LoginController {

    /**
     * 登录页面
     */
    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("title", "智慧商品信息管理系统 - 登录");
        return "login";
    }
}