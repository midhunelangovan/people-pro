package com.peoplepro.DataModel;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import kals.com.core.model.Audit;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
public class Leave extends Audit {

    private Long id;
    private Long employeeId;
    
    @NotNull(message = "Leave type cannot be null")
    private String leaveType;
    
    @NotNull(message = "From date cannot be null")
    private ZonedDateTime fromDate;
    
    @NotNull(message = "To date cannot be null")
    private ZonedDateTime toDate;
    
    @NotBlank(message = "Reason cannot be blank")
    private String reason;
    private Long noOfDays;
    private String status;
    private String modifiedBy;
    private ZonedDateTime modifiedOn;
    private String comments;

}
