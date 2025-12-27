package com.example.studentapp.exception;

/**
 * 所有业务相关异常的基类
 */
public class BaseBusinessException extends RuntimeException {

    private final int code;

    public BaseBusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public int getCode() {
        return code;
    }
}
