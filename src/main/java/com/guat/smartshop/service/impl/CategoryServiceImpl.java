package com.guat.smartshop.service.impl;

import com.guat.smartshop.entity.Category;
import com.guat.smartshop.mapper.CategoryMapper;
import com.guat.smartshop.service.CategoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.TimeUnit;

/**
 * 商品分类服务实现类
 * - 声明式缓存：@Cacheable（根据ID查询）
 * - @CachePut：更新同步缓存
 * - @CacheEvict：删除清理缓存
 * - RedisTemplate：列表缓存控制
 */
@Service
public class CategoryServiceImpl implements CategoryService {

    private static final Logger log = LoggerFactory.getLogger(CategoryServiceImpl.class);

    private static final String CATEGORY_LIST_KEY = "cache:category:list";
    private static final long CATEGORY_LIST_TTL = 30;

    @Autowired
    private CategoryMapper categoryMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 查询所有分类
     * 优先查 Redis → 没有则查 MySQL 并写入 Redis（设置过期时间）
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<Category> findAll() {
        // 1. 优先从 Redis 中获取
        Object cached = redisTemplate.opsForValue().get(CATEGORY_LIST_KEY);
        if (cached != null) {
            log.info("====== Redis 缓存命中：分类列表从 Redis 获取，未执行 SQL 查询 ======");
            return (List<Category>) cached;
        }

        // 2. Redis 未命中，查询 MySQL
        log.info("====== Redis 未命中：分类列表从 MySQL 查询 ======");
        List<Category> categories = categoryMapper.findAll();

        // 3. 将结果写入 Redis，设置过期时间
        if (categories != null && !categories.isEmpty()) {
            redisTemplate.opsForValue().set(CATEGORY_LIST_KEY, categories, CATEGORY_LIST_TTL, TimeUnit.MINUTES);
            log.info("====== 分类列表已写入 Redis 缓存，过期时间：{} 分钟 ======", CATEGORY_LIST_TTL);
        }

        return categories;
    }

    /**
     * 根据ID查询分类 - 声明式缓存
     * @Cacheable：缓存中有则直接返回，无则执行方法体并缓存结果
     */
    @Override
    @Cacheable(value = "category", key = "#id", unless = "#result == null")
    public Category findById(Integer id) {
        log.info("====== @Cacheable 未命中：根据ID查询分类，执行 SQL 查询 ======");
        return categoryMapper.findById(id);
    }

    /**
     * 新增分类
     * 新增后清理列表缓存
     */
    @Override
    @Transactional
    public Category save(Category category) {
        categoryMapper.insert(category);
        log.info("====== 新增分类成功，清理列表缓存 ======");
        // 新增后清理 Redis 列表缓存，保证数据一致性
        redisTemplate.delete(CATEGORY_LIST_KEY);
        return category;
    }

    /**
     * 更新分类 - @CachePut 同步更新缓存
     * 每次都会执行方法体，并将结果更新到缓存
     */
    @Override
    @CachePut(value = "category", key = "#category.id")
    @Transactional
    public Category update(Category category) {
        log.info("====== @CachePut：更新分类并同步缓存，ID = {} ======", category.getId());
        categoryMapper.update(category);
        // 更新后清理列表缓存
        redisTemplate.delete(CATEGORY_LIST_KEY);
        return category;
    }

    /**
     * 删除分类 - @CacheEvict 清理缓存
     * 删除数据的同时从缓存中移除
     */
    @Override
    @CacheEvict(value = "category", key = "#id")
    @Transactional
    public void deleteById(Integer id) {
        log.info("====== @CacheEvict：删除分类并清理缓存，ID = {} ======", id);
        categoryMapper.deleteById(id);
        // 删除后清理列表缓存
        redisTemplate.delete(CATEGORY_LIST_KEY);
    }
}