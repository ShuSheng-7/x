package com.guat.smartshop.entity;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * 商品实体类 - 对应 product 表
 */
@Data
public class Product implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 商品ID */
    private Integer id;

    /** 商品名称 */
    private String name;

    /** 商品图片URL */
    private String photoUrl;

    /** 商品价格 */
    private Double price;

    /** 商品描述 */
    private String descp;

    /** 发布日期 */
    private LocalDate releaseDate;

    /** 分类ID */
    private Integer catId;

    /** 分类名称（多表联查时使用） */
    private String categoryName;
}