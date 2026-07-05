package com.guat.smartshop.service;

import com.guat.smartshop.entity.User;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {

    /**
     * 根据用户名查询用户
     */
    User findByUsername(String username);

    /**
     * 根据用户ID查询角色列表
     */
    List<String> findRolesByUserId(Integer userId);

    /**
     * 根据ID查询用户
     */
    User findById(Integer id);
}