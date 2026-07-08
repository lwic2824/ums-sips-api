package com.sysco.umssips.api.exception;

public class ResourceNotFoundException extends RuntimeException {

    private final ErrorCode errorCode;

    public ResourceNotFoundException(String message) {
        super(message);
        this.errorCode = ErrorCode.RESOURCE_NOT_FOUND;
    }

    public ResourceNotFoundException(String resourceName, Object id) {
        super(resourceName + " not found with id: " + id);
        this.errorCode = ErrorCode.RESOURCE_NOT_FOUND;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}

