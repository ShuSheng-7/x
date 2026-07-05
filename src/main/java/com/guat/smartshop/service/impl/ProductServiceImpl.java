package com.guat.smartshop.service.impl;

import com.guat.smartshop.dto.ProductSearchDTO;
import com.guat.smartshop.entity.Product;
import com.guat.smartshop.mapper.ProductMapper;
import com.guat.smartshop.service.ProductService;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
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
 * 商品服务实现类
 * - 声明式缓存：@Cacheable（根据ID查询）
 * - @CachePut：更新同步缓存
 * - @CacheEvict：删除清理缓存
 * - RedisTemplate：复杂列表缓存控制
 */
@Service
public class ProductServiceImpl implements ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductServiceImpl.class);

    private static final String PRODUCT_LIST_KEY_PREFIX = "cache:product:list:";
    private static final long PRODUCT_LIST_TTL = 10;

    @Autowired
    private ProductMapper productMapper;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    /**
     * 查询所有商品（含分类名称）
     * 优先查 Redis → 没有则查 MySQL 并写入 Redis
     */
    @Override
    @SuppressWarnings("unchecked")
    public List<Product> findAllWithCategory() {
        String cacheKey = PRODUCT_LIST_KEY_PREFIX + "all";

        // 1. 优先从 Redis 中获取
        Object cached = redisTemplate.opsForValue().get(cacheKey);
        if (cached != null) {
            log.info("====== Redis 缓存命中：商品列表从 Redis 获取，未执行 SQL 查询 ======");
            return (List<Product>) cached;
        }

        // 2. Redis 未命中，查询 MySQL
        log.info("====== Redis 未命中：商品列表从 MySQL 查询 ======");
        List<Product> products = productMapper.findAllWithCategory();

        // 3. 将结果写入 Redis，设置过期时间
        if (products != null && !products.isEmpty()) {
            redisTemplate.opsForValue().set(cacheKey, products, PRODUCT_LIST_TTL, TimeUnit.MINUTES);
            log.info("====== 商品列表已写入 Redis 缓存，过期时间：{} 分钟 ======", PRODUCT_LIST_TTL);
        }

        return products;
    }

    /**
     * 根据ID查询商品（含分类名称）
     */
    @Override
    public Product findByIdWithCategory(Integer id) {
        return productMapper.findByIdWithCategory(id);
    }

    /**
     * 根据ID查询商品 - 声明式缓存
     * @Cacheable：缓存中有则直接返回，无则执行方法体并缓存结果
     */
    @Override
    @Cacheable(value = "product", key = "#id", unless = "#result == null")
    public Product findById(Integer id) {
        log.info("====== @Cacheable 未命中：根据ID查询商品，执行 SQL 查询 ======");
        return productMapper.findById(id);
    }

    /**
     * 动态条件组合查询 + 物理分页
     * 使用 PageHelper.startPage() 实现分页
     */
    @Override
    public PageInfo<Product> searchByConditions(ProductSearchDTO searchDTO) {
        log.info("====== 动态条件查询：name={}, catId={}, minPrice={}, maxPrice={}, page={}, size={} ======",
                searchDTO.getName(), searchDTO.getCatId(), searchDTO.getMinPrice(),
                searchDTO.getMaxPrice(), searchDTO.getPageNum(), searchDTO.getPageSize());

        // 物理分页：PageHelper.startPage() 必须在查询前调用
        PageHelper.startPage(searchDTO.getPageNum(), searchDTO.getPageSize());
        List<Product> products = productMapper.searchByConditions(
                searchDTO.getName(),
                searchDTO.getCatId(),
                searchDTO.getMinPrice(),
                searchDTO.getMaxPrice());

        return new PageInfo<>(products);
    }

    /**
     * 新增商品
     * 新增后清理相关列表缓存
     */
    @Override
    @Transactional
    public Product save(Product product) {
        productMapper.insert(product);
        log.info("====== 新增商品成功，清理列表缓存 ======");
        // 新增后清理 Redis 列表缓存，保证数据一致性
        clearProductListCache();
        return product;
    }

    /**
     * 更新商品 - @CachePut 同步更新缓存
     * 每次都会执行方法体，并将结果更新到缓存
     */
    @Override
    @CachePut(value = "product", key = "#product.id")
    @Transactional
    public Product update(Product product) {
        log.info("====== @CachePut：更新商品并同步缓存，ID = {} ======", product.getId());
        productMapper.update(product);
        // 更新后清理列表缓存
        clearProductListCache();
        return product;
    }

    /**
     * 删除商品 - @CacheEvict 清理缓存
     * 删除数据的同时从缓存中移除
     */
    @Override
    @CacheEvict(value = "product", key = "#id")
    @Transactional
    public void deleteById(Integer id) {
        log.info("====== @CacheEvict：删除商品并清理缓存，ID = {} ======", id);
        productMapper.deleteById(id);
        // 删除后清理列表缓存
        clearProductListCache();
    }

    /**
     * 根据分类ID查询商品列表
     */
    @Override
    public List<Product> findByCatId(Integer catId) {
        return productMapper.findByCatId(catId);
    }

    /**
     * 清理商品列表相关缓存
     */
    private void clearProductListCache() {
        String cacheKey = PRODUCT_LIST_KEY_PREFIX + "all";
        redisTemplate.delete(cacheKey);
        log.info("====== 已清理商品列表 Redis 缓存：{} ======", cacheKey);
    }
}