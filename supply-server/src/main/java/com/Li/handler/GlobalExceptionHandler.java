package com.Li.handler;

import com.Li.exception.BusinessException;
import com.Li.exception.SystemException;
import com.Li.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    /**
     * 捕获业务异常
     */
    @ExceptionHandler(BusinessException.class)
    public Result businessHandler(BusinessException e) {
        log.error("发生业务异常！原因是：{}", e.getMessage());
        return Result.error(e.getMessage());
    }

    /**
     * 捕获系统异常
     */
    @ExceptionHandler(SystemException.class)
    public Result systemHandler(SystemException e) {
        log.error("发生系统异常！原因是：{}", e.getMessage());
        return Result.error(e.getMessage());
    }

    /**
     * 捕获SQL错误异常
     */
    @ExceptionHandler(SQLException.class)
    public Result sqlHandler(SQLException  e) {
        log.error("发生SQL错误异常！原因是：{}", e.getMessage());
        return Result.error("发生SQL错误异常！请联系管理员");
    }

    /**
     * 捕获其他异常
     */
     @ExceptionHandler(Exception.class)
     public Result otherHandler(Exception e) {
            log.error("发生未知异常！原因是：{}", e.getMessage(),e);
            return Result.error("发生未知异常！请联系管理员");
     }
}
