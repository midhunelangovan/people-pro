package com.peoplepro.Enum;

import lombok.Getter;

@Getter
public enum EmployeeStatus {

    ACTIVE("Active"),
    INACTIVE("InActive");

    private final String employeeStatus;

    EmployeeStatus(String employeeStatus) {
        this.employeeStatus = employeeStatus;
    }

}
