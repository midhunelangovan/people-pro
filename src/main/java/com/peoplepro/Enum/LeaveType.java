package com.peoplepro.Enum;

import lombok.Getter;

@Getter
public enum LeaveType {

    SICK_LEAVE("SickLeave"),
    CASUAL_LEAVE("CasualLeave"),
    RESTRICTED_HOLIDAY("RestrictedHoliday"),
    EARNED_LEAVE("EarnedLeave"),
    MATERNITY_LEAVE("MaternityLeave"),
    PATERNITY_LEAVE("PaternityLeave"),
    UNPAID_LEAVE("UnpaidLeave"),
    COMPENSATION_LEAVE("CompensationLeave");

    private final String leaveType;

    LeaveType(String leaveType) {
        this.leaveType = leaveType;
    }
}
