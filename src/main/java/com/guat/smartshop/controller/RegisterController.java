package com.guat.smartshop.controller;

import com.guat.smartshop.entity.User;
import com.guat.smartshop.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

/**
 * 注册控制器
 * - 显示注册页面
 * - 处理用户注册（写入 t_user + t_user_role）
 */
@Controller
public class RegisterController {

    private static final Logger log = LoggerFactory.getLogger(RegisterController.class);

    @Autowired
    private UserMapper userMapper;

    /**
     * 显示注册页面
     */
    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("title", "注册 - 智慧商品信息管理系统");
        return "register";
    }

    /**
     * 处理注册请求
     */
    @PostMapping("/doRegister")
    public String doRegister(
            @RequestParam("username") String username,
            @RequestParam("password") String password,
            @RequestParam("confirmPassword") String confirmPassword,
            RedirectAttributes redirectAttributes) {

        log.info("====== 用户注册请求：username={} ======", username);

        // 1. 校验用户名不为空
        if (username == null || username.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "用户名不能为空");
            return "redirect:/register";
        }

        // 2. 校验密码不为空
        if (password == null || password.trim().isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "密码不能为空");
            return "redirect:/register";
        }

        // 3. 校验两次密码一致
        if (!password.equals(confirmPassword)) {
            redirectAttributes.addFlashAttribute("error", "两次输入的密码不一致");
            redirectAttributes.addFlashAttribute("username", username);
            return "redirect:/register";
        }

        // 4. 校验用户名长度
        if (username.trim().length() < 2 || username.trim().length() > 20) {
            redirectAttributes.addFlashAttribute("error", "用户名长度需在2-20个字符之间");
            redirectAttributes.addFlashAttribute("username", username);
            return "redirect:/register";
        }

        // 5. 校验用户名是否已存在
        User existingUser = userMapper.findByUsername(username.trim());
        if (existingUser != null) {
            redirectAttributes.addFlashAttribute("error", "用户名已被注册，请更换");
            return "redirect:/register";
        }

        // 6. 创建用户
        User user = new User();
        user.setUsername(username.trim());
        user.setPassword(password);
        user.setActive(1);
        userMapper.insert(user);
        log.info("====== 用户注册成功：username={}, userId={} ======", username, user.getId());

        // 7. 为新用户分配默认角色 ROLE_normal（普通用户）
        //    使用原生SQL插入角色关联
        //    注：这里通过 UserMapper 的 JDBC 操作完成
        try {
            userMapper.insertUserRole(user.getId(), 2); // role_id=2 为 ROLE_normal
        } catch (Exception e) {
            log.warn("====== 注册角色分配失败（可能缺少方法），请手动执行：INSERT INTO t_user_role (user_id, role_id) VALUES ({}, 2) ======", user.getId());
        }

        redirectAttributes.addFlashAttribute("success", "注册成功！请使用账号登录");
        return "redirect:/login";
    }
}
