package com.guat.smartshop.service;

import com.guat.smartshop.entity.OperationLog;
import java.util.List;

public interface OperationLogService {
    List<OperationLog> findAll();
    void save(OperationLog log);
    void deleteById(Integer id);
    int count();
}
