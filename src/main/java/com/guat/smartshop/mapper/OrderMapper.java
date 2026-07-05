package com.guat.smartshop.mapper;

import com.guat.smartshop.entity.Order;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface OrderMapper {
    @Select("SELECT * FROM `order` ORDER BY create_time DESC")
    List<Order> findAll();

    @Select("SELECT * FROM `order` WHERE id = #{id}")
    Order findById(Integer id);

    @Select("SELECT * FROM `order` WHERE status = #{status} ORDER BY create_time DESC")
    List<Order> findByStatus(String status);

    @Select("SELECT * FROM `order` WHERE order_no LIKE CONCAT('%',#{keyword},'%') OR product_name LIKE CONCAT('%',#{keyword},'%') ORDER BY create_time DESC")
    List<Order> searchByKeyword(String keyword);

    @Insert("INSERT INTO `order` (order_no, product_id, product_name, category, price, quantity, total_price, status) " +
            "VALUES (#{orderNo}, #{productId}, #{productName}, #{category}, #{price}, #{quantity}, #{totalPrice}, #{status})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(Order order);

    @Update("UPDATE `order` SET status = #{status} WHERE id = #{id}")
    int updateStatus(@Param("id") Integer id, @Param("status") String status);

    @Delete("DELETE FROM `order` WHERE id = #{id}")
    int deleteById(Integer id);

    @Select("SELECT COUNT(*) FROM `order`")
    int count();

    @Select("SELECT COUNT(*) FROM `order` WHERE status = #{status}")
    int countByStatus(String status);

    @Select("SELECT IFNULL(SUM(total_price),0) FROM `order` WHERE status = '已完成'")
    Double sumCompletedAmount();

    @Select("SELECT IFNULL(AVG(total_price),0) FROM `order`")
    Double avgOrderAmount();
}
