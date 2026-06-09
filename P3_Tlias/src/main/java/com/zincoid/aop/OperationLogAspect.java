package com.zincoid.aop;

import com.zincoid.mapper.OperateLogMapper;
import com.zincoid.pojo.OperateLog;
import com.zincoid.utils.CurrentHolder;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Arrays;

@Slf4j
@Aspect
@Component
public class OperationLogAspect
{
    @Autowired
    private OperateLogMapper operateLogMapper;

    @Around("@annotation(com.zincoid.anno.Log)")
    public Object logOperation(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        // 执行目标方法
        Object result = joinPoint.proceed();
        // 计算耗时
        long endTime = System.currentTimeMillis();
        long costTime = endTime - startTime;

        // 构建日志实体
        OperateLog log = new OperateLog();
        log.setOperateEmpId(getCurrentUserId());  // 这里需要你根据实际情况获取当前用户ID
        log.setOperateTime(LocalDateTime.now());
        log.setClassName(joinPoint.getTarget().getClass().getName());
        log.setMethodName(joinPoint.getSignature().getName());
        log.setMethodParams(Arrays.toString(joinPoint.getArgs()));
        log.setReturnValue(result != null ? result.toString() : "void");
        log.setCostTime(costTime);
        
        // 保存日志
        OperationLogAspect.log.info("记录操作日志: {}", log);
        operateLogMapper.insert(log);

        return result;
    }

    private Integer getCurrentUserId() {
        return CurrentHolder.getCurrentId();
    }
}