package com.example.studentapp.exception;

/**
 * 通用业务异常（400）
 */
public class BusinessException extends BaseBusinessException {

    public BusinessException(String message) {
        super(400, message);
    }
}

