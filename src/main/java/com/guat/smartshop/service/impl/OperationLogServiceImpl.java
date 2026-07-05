package com.guat.smartshop.service.impl;

import com.guat.smartshop.entity.OperationLog;
import com.guat.smartshop.mapper.OperationLogMapper;
import com.guat.smartshop.service.OperationLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class OperationLogServiceImpl implements OperationLogService {
    @Autowired
    private OperationLogMapper operationLogMapper;

    @Override
    public List<OperationLog> findAll() { return operationLogMapper.findAll(); }
    @Override
    @Transactional
    public void save(OperationLog log) { operationLogMapper.insert(log); }
    @Override
    @Transactional
    public void deleteById(Integer id) { operationLogMapper.deleteById(id); }
    @Override
    public int count() { return operationLogMapper.count(); }
}
