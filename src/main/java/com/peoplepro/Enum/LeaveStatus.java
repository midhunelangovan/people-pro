package com.peoplepro.Enum;

import lombok.Getter;

@Getter
public enum LeaveStatus {

    PENDING("Pending"),
    APPROVED("Approved"),
    REJECTED("Rejected"),
    CANCELLED("Cancelled");

    private final String leaveStatus;

    LeaveStatus(String leaveStatus) {
        this.leaveStatus = leaveStatus;
    }

}
