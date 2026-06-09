package com.zincoid.exception;

import com.zincoid.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice  // @ControllerAdvice + @ResponseBody
public class GlobalExceptionHandler
{
    @ExceptionHandler
    public Result handleException(Exception e) {
        log.error("[GlobalExceptionHandler] ", e);
        return Result.error("服务器异常");
    }

    @ExceptionHandler
    public Result handleDuplicateKeyException(DuplicateKeyException e) {
        log.error("[GlobalExceptionHandler] ", e);
        return Result.error("存在重复值");
    }
}
