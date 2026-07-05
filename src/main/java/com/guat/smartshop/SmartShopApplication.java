package com.guat.smartshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

/**
 * 智慧商品信息管理系统 - 启动类
 * @EnableCaching 开启声明式缓存支持（@Cacheable / @CachePut / @CacheEvict）
 */
@SpringBootApplication
@EnableCaching
public class SmartShopApplication {

    public static void main(String[] args) {
        SpringApplication.run(SmartShopApplication.class, args);
        System.out.println("========================================");
        System.out.println("  智慧商品信息管理系统 启动成功！");
        System.out.println("  访问地址: http://localhost:8080");
        System.out.println("  管理员账号: admin / 123456 (全部权限)");
        System.out.println("  普通用户: bob / 123456 (仅查看权限)");
        System.out.println("========================================");
    }
}