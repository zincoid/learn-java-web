package com.zincoid.service.impl;

import com.zincoid.mapper.EmpLogMapper;
import com.zincoid.pojo.EmpLog;
import com.zincoid.service.EmpLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
public class EmpLogServiceImpl implements EmpLogService
{
    @Autowired
    private EmpLogMapper empLogMapper;

    @Transactional(propagation = Propagation.REQUIRES_NEW)  // 在新事务中执行
    @Override
    public void addLog(EmpLog empLog) {
        empLogMapper.add(empLog);
    }
}
