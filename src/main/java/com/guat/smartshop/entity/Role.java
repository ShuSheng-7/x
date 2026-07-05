package com.guat.smartshop.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 角色实体类 - 对应 t_role 表
 */
@Data
public class Role implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 角色ID */
    private Integer id;

    /** 角色名（如 ROLE_admin, ROLE_normal） */
    private String role;

    /** 角色显示名称 */
    private String roleName;
}