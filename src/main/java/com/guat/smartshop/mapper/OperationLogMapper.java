package com.guat.smartshop.mapper;

import com.guat.smartshop.entity.OperationLog;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface OperationLogMapper {
    @Select("SELECT * FROM operation_log ORDER BY create_time DESC")
    List<OperationLog> findAll();

    @Select("SELECT * FROM operation_log WHERE id = #{id}")
    OperationLog findById(Integer id);

    @Insert("INSERT INTO operation_log (username, operation, module, detail, ip) " +
            "VALUES (#{username}, #{operation}, #{module}, #{detail}, #{ip})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(OperationLog log);

    @Delete("DELETE FROM operation_log WHERE id = #{id}")
    int deleteById(Integer id);

    @Select("SELECT COUNT(*) FROM operation_log")
    int count();
}
