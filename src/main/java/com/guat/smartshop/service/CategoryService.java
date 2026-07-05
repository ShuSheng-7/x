package com.guat.smartshop.service;

import com.guat.smartshop.entity.Category;

import java.util.List;

/**
 * 商品分类服务接口
 */
public interface CategoryService {

    /**
     * 查询所有分类（使用 Redis 缓存）
     */
    List<Category> findAll();

    /**
     * 根据ID查询分类（使用 @Cacheable）
     */
    Category findById(Integer id);

    /**
     * 新增分类
     */
    Category save(Category category);

    /**
     * 更新分类（使用 @CachePut）
     */
    Category update(Category category);

    /**
     * 删除分类（使用 @CacheEvict）
     */
    void deleteById(Integer id);
}