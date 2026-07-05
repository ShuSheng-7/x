package com.guat.smartshop.mapper;

import com.guat.smartshop.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Options;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Result;
import org.apache.ibatis.annotations.Results;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 用户 Mapper 接口
 */
@Mapper
public interface UserMapper {

    /**
     * 根据用户名查询用户
     */
    @Select("SELECT id, username, password, active FROM t_user WHERE username = #{username}")
    User findByUsername(String username);

    /**
     * 根据用户ID查询角色列表
     */
    @Select("SELECT r.role FROM t_role r " +
            "INNER JOIN t_user_role ur ON r.id = ur.role_id " +
            "WHERE ur.user_id = #{userId}")
    List<String> findRolesByUserId(Integer userId);

    /**
     * 根据ID查询用户
     */
    @Select("SELECT id, username, password, active FROM t_user WHERE id = #{id}")
    User findById(Integer id);

    /**
     * 查询所有用户
     */
    @Select("SELECT id, username, password, active FROM t_user ORDER BY id")
    @Results({
        @Result(column = "id", property = "id")
    })
    List<User> findAll();

    /**
     * 插入新用户（注册使用）
     * @return 插入行数
     */
    @Insert("INSERT INTO t_user (username, password, active) VALUES (#{username}, #{password}, #{active})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    /**
     * 为用户分配角色（注册时自动分配默认角色）
     * @param userId 用户ID
     * @param roleId 角色ID（2=ROLE_normal）
     */
    @Insert("INSERT INTO t_user_role (user_id, role_id) VALUES (#{userId}, #{roleId})")
    int insertUserRole(@Param("userId") Integer userId, @Param("roleId") Integer roleId);
}
