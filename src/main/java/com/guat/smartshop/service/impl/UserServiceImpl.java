package com.guat.smartshop.service.impl;

import com.guat.smartshop.entity.User;
import com.guat.smartshop.mapper.UserMapper;
import com.guat.smartshop.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户服务实现类
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserMapper userMapper;

    @Override
    public User findByUsername(String username) {
        return userMapper.findByUsername(username);
    }

    @Override
    public List<String> findRolesByUserId(Integer userId) {
        return userMapper.findRolesByUserId(userId);
    }

    @Override
    public User findById(Integer id) {
        return userMapper.findById(id);
    }
}