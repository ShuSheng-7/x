package com.guat.smartshop.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户角色关联实体类 - 对应 t_user_role 表
 */
@Data
public class UserRole implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 关联ID */
    private Integer id;

    /** 用户ID */
    private Integer userId;

    /** 角色ID */
    private Integer roleId;

    /** 角色名称（连表查询时使用） */
    private String role;
}