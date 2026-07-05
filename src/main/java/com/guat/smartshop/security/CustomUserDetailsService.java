package com.guat.smartshop.security;

import com.guat.smartshop.entity.SecurityUser;
import com.guat.smartshop.entity.User;
import com.guat.smartshop.mapper.UserMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * 自定义 UserDetailsService
 * 从 t_user 和 t_user_role 表中加载真实账号与权限信息进行身份比对
 */
@Component
public class CustomUserDetailsService implements UserDetailsService {

    private static final Logger log = LoggerFactory.getLogger(CustomUserDetailsService.class);

    @Autowired
    private UserMapper userMapper;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.info("====== Spring Security 登录验证：用户名 = {} ======", username);

        // 1. 从数据库查询用户
        User user = userMapper.findByUsername(username);
        if (user == null) {
            log.error("====== 用户不存在：{} ======", username);
            throw new UsernameNotFoundException("用户不存在: " + username);
        }

        // 2. 检查用户是否激活
        if (user.getActive() == null || user.getActive() != 1) {
            log.error("====== 用户已被禁用：{} ======", username);
            throw new UsernameNotFoundException("用户已被禁用: " + username);
        }

        // 3. 查询用户角色列表
        List<String> roles = userMapper.findRolesByUserId(user.getId());
        log.info("====== 用户 {} 拥有角色：{} ======", username, roles);

        // 4. 构建 Spring Security UserDetails 对象
        return new SecurityUser(user, roles);
    }
}