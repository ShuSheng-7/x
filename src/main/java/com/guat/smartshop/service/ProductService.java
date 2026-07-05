package com.guat.smartshop.service;

import com.guat.smartshop.dto.ProductSearchDTO;
import com.guat.smartshop.entity.Product;
import com.github.pagehelper.PageInfo;

import java.util.List;

/**
 * 商品服务接口
 */
public interface ProductService {

    /**
     * 查询所有商品（含分类名称）
     */
    List<Product> findAllWithCategory();

    /**
     * 根据ID查询商品（含分类名称）
     */
    Product findByIdWithCategory(Integer id);

    /**
     * 根据ID查询商品（使用 @Cacheable）
     */
    Product findById(Integer id);

    /**
     * 动态条件组合查询 + 分页
     */
    PageInfo<Product> searchByConditions(ProductSearchDTO searchDTO);

    /**
     * 新增商品
     */
    Product save(Product product);

    /**
     * 更新商品（使用 @CachePut）
     */
    Product update(Product product);

    /**
     * 删除商品（使用 @CacheEvict）
     */
    void deleteById(Integer id);

    /**
     * 根据分类ID查询商品列表
     */
    List<Product> findByCatId(Integer catId);
}