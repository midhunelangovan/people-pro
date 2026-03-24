package com.peoplepro.DataModel;

import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class Leave {

    private Long id;
    private Long employeeId;
    private String leaveType;
    private ZonedDateTime fromDate;
    private ZonedDateTime toDate;
    private String reason;
    private Long noOfDays;
    private String status;
    private String modifiedBy;
    private ZonedDateTime modifiedOn;
    private String comments;

}
