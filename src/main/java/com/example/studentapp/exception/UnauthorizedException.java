package com.example.studentapp.exception;

public class UnauthorizedException extends BaseBusinessException {

    public UnauthorizedException(String message) {
        super(401, message);
    }
}

