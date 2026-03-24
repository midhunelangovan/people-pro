package com.peoplepro.authservice.Enum;

import lombok.Getter;

@Getter
public enum AuthorizationConstants {

    USER_ID("userId"),
    USER_NAME("userName"),
    USER_ROLE("userRole"),
    EXPIRY("exp"),
    EMPLOYEE_ID("employeeId"),
    EMAIL("email");

    private final String field;

    AuthorizationConstants(String field) {
        this.field = field;
    }
}
