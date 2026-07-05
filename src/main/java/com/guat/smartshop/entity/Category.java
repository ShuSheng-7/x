package com.guat.smartshop.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 商品分类实体类 - 对应 category 表
 */
@Data
public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 分类ID */
    private Integer id;

    /** 分类名称 */
    private String name;

    /** 分类描述 */
    private String descp;
}