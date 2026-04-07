package com.Li.exception;

/**
 * 系统异常
 */
public class SystemException extends RuntimeException {
    public SystemException() {
    }
    public SystemException(String message) {
        super(message);
    }
}
