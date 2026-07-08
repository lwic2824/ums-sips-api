package com.sysco.umssips.api.exception;

import lombok.Getter;

@Getter
public enum ErrorCode {

    RESOURCE_NOT_FOUND("SIPS-1001", "Resource not found"),
    DUPLICATE_RESOURCE("SIPS-1002", "Duplicate resource"),
    INVALID_REQUEST("SIPS-1003", "Invalid request"),
    VALIDATION_FAILURE("SIPS-1004", "Validation failure"),
    DATA_INTEGRITY_VIOLATION("SIPS-1005", "Data integrity violation"),
    MISSING_REQUEST_PARAMETER("SIPS-1100", "Missing request parameter"),
    INTERNAL_SERVER_ERROR("SIPS-9999", "Internal server error");

    private final String code;
    private final String defaultMessage;

    ErrorCode(String code, String defaultMessage) {
        this.code = code;
        this.defaultMessage = defaultMessage;
    }
}

