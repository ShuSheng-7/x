package com.guat.smartshop.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class Order implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String orderNo;
    private Integer productId;
    private String productName;
    private String category;
    private Double price;
    private Integer quantity;
    private Double totalPrice;
    private String status; // 已完成、已取消、待发货、已发货
    private LocalDateTime createTime;
}
