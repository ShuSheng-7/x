package com.guat.smartshop.mapper;

import com.guat.smartshop.entity.Product;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 商品 Mapper 接口
 */
@Mapper
public interface ProductMapper {

    /**
     * 多表联查 - 获取所有商品及其分类名称
     */
    @Select("SELECT p.id, p.name, p.photo_url, p.price, p.descp, p.release_date, p.cat_id, " +
            "c.name AS category_name " +
            "FROM product p LEFT JOIN category c ON p.cat_id = c.id " +
            "ORDER BY p.id DESC")
    @Results({
            @Result(column = "photo_url", property = "photoUrl"),
            @Result(column = "release_date", property = "releaseDate"),
            @Result(column = "cat_id", property = "catId"),
            @Result(column = "category_name", property = "categoryName")
    })
    List<Product> findAllWithCategory();

    /**
     * 根据ID查询商品（含分类名称）
     */
    @Select("SELECT p.id, p.name, p.photo_url, p.price, p.descp, p.release_date, p.cat_id, " +
            "c.name AS category_name " +
            "FROM product p LEFT JOIN category c ON p.cat_id = c.id " +
            "WHERE p.id = #{id}")
    @Results({
            @Result(column = "photo_url", property = "photoUrl"),
            @Result(column = "release_date", property = "releaseDate"),
            @Result(column = "cat_id", property = "catId"),
            @Result(column = "category_name", property = "categoryName")
    })
    Product findByIdWithCategory(Integer id);

    /**
     * 根据ID查询商品
     */
    @Select("SELECT id, name, photo_url, price, descp, release_date, cat_id FROM product WHERE id = #{id}")
    @Results({
            @Result(column = "photo_url", property = "photoUrl"),
            @Result(column = "release_date", property = "releaseDate"),
            @Result(column = "cat_id", property = "catId")
    })
    Product findById(Integer id);

    /**
     * 动态条件组合查询 + 多表联查（使用 XML 实现）
     */
    List<Product> searchByConditions(
            @Param("name") String name,
            @Param("catId") Integer catId,
            @Param("minPrice") Double minPrice,
            @Param("maxPrice") Double maxPrice);

    /**
     * 新增商品
     */
    @Insert("INSERT INTO product (name, photo_url, price, descp, release_date, cat_id) " +
            "VALUES (#{name}, #{photoUrl}, #{price}, #{descp}, #{releaseDate}, #{catId})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(Product product);

    /**
     * 更新商品
     */
    @Update("UPDATE product SET name = #{name}, photo_url = #{photoUrl}, price = #{price}, " +
            "descp = #{descp}, release_date = #{releaseDate}, cat_id = #{catId} " +
            "WHERE id = #{id}")
    int update(Product product);

    /**
     * 删除商品
     */
    @Delete("DELETE FROM product WHERE id = #{id}")
    int deleteById(Integer id);

    /**
     * 根据分类ID查询商品数量
     */
    @Select("SELECT COUNT(*) FROM product WHERE cat_id = #{catId}")
    int countByCatId(Integer catId);

    /**
     * 根据分类ID查询商品列表
     */
    @Select("SELECT p.id, p.name, p.photo_url, p.price, p.descp, p.release_date, p.cat_id, " +
            "c.name AS category_name " +
            "FROM product p LEFT JOIN category c ON p.cat_id = c.id " +
            "WHERE p.cat_id = #{catId} " +
            "ORDER BY p.id DESC")
    @Results({
            @Result(column = "photo_url", property = "photoUrl"),
            @Result(column = "release_date", property = "releaseDate"),
            @Result(column = "cat_id", property = "catId"),
            @Result(column = "category_name", property = "categoryName")
    })
    List<Product> findByCatId(Integer catId);
}