package com.guat.smartshop.entity;

import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class OperationLog implements Serializable {
    private static final long serialVersionUID = 1L;
    private Integer id;
    private String username;
    private String operation;
    private String module;
    private String detail;
    private String ip;
    private LocalDateTime createTime;
}
