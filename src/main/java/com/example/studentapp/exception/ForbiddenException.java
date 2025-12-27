package com.example.studentapp.exception;

public class ForbiddenException extends BaseBusinessException {

    public ForbiddenException(String message) {
        super(403, message);
    }
}
