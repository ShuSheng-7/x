package com.guat.smartshop.entity;

import lombok.Data;

import java.io.Serializable;

/**
 * 用户实体类 - 对应 t_user 表
 */
@Data
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Integer id;

    /** 登录账号 */
    private String username;

    /** 登录密码 */
    private String password;

    /** 是否可用: 1可用, 0不可用 */
    private Integer active;
}