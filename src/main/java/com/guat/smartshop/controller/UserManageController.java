package com.guat.smartshop.controller;

import com.guat.smartshop.entity.User;
import com.guat.smartshop.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.List;

@Controller
@RequestMapping("/user")
public class UserManageController {
    @Autowired
    private UserMapper userMapper;

    @GetMapping("/list")
    public String list(Model model) {
        List<User> users = userMapper.findAll();
        model.addAttribute("users", users);
        return "user/list";
    }
}
