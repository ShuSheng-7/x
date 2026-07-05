package com.guat.smartshop.vo;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * 商品视图对象 - 用于前端展示
 */
@Data
public class ProductVO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer id;
    private String name;
    private String photoUrl;
    private Double price;
    private String descp;
    private LocalDate releaseDate;
    private Integer catId;
    private String categoryName;

    /** 格式化后的价格字符串 */
    public String getPriceFormatted() {
        if (price == null) {
            return "0.00";
        }
        return String.format("%.2f", price);
    }
}