package com.guat.smartshop.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 商品搜索条件DTO - 用于接收前端查询参数
 */
@Data
public class ProductSearchDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 商品名称（模糊搜索） */
    private String name;

    /** 分类ID */
    private Integer catId;

    /** 最低价格 */
    private Double minPrice;

    /** 最高价格 */
    private Double maxPrice;

    /** 当前页码 */
    private Integer pageNum = 1;

    /** 每页条数 */
    private Integer pageSize = 10;
}