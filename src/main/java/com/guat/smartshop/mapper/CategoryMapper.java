package com.guat.smartshop.mapper;

import com.guat.smartshop.entity.Category;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 商品分类 Mapper 接口
 */
@Mapper
public interface CategoryMapper {

    /**
     * 查询所有分类
     */
    @Select("SELECT id, name, descp FROM category ORDER BY id ASC")
    List<Category> findAll();

    /**
     * 根据ID查询分类
     */
    @Select("SELECT id, name, descp FROM category WHERE id = #{id}")
    Category findById(Integer id);

    /**
     * 新增分类
     */
    @Insert("INSERT INTO category (name, descp) VALUES (#{name}, #{descp})")
    @Options(useGeneratedKeys = true, keyProperty = "id", keyColumn = "id")
    int insert(Category category);

    /**
     * 更新分类
     */
    @Update("UPDATE category SET name = #{name}, descp = #{descp} WHERE id = #{id}")
    int update(Category category);

    /**
     * 删除分类
     */
    @Delete("DELETE FROM category WHERE id = #{id}")
    int deleteById(Integer id);

    /**
     * 根据名称查询分类
     */
    @Select("SELECT id, name, descp FROM category WHERE name = #{name}")
    Category findByName(String name);
}