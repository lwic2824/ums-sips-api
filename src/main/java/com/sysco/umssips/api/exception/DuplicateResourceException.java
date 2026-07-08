package com.sysco.umssips.api.exception;

public class DuplicateResourceException extends RuntimeException {

    private final ErrorCode errorCode;

    public DuplicateResourceException(String message) {
        super(message);
        this.errorCode = ErrorCode.DUPLICATE_RESOURCE;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}

