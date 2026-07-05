package com.guat.smartshop.entity;

import lombok.Data;
import java.io.Serializable;

@Data
public class DashboardStats implements Serializable {
    private static final long serialVersionUID = 1L;
    private long productCount;
    private long categoryCount;
    private long orderCount;
    private double avgPrice;
    private long logCount;
    private double totalAmount;
}
