package com.peoplepro.DataModel;

import com.peoplepro.Enum.EmployeeStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String userRole;
    private String mobileNumber;
    private String designation;
    private EmployeeStatus status;
    private String departmentName;
    private Long departmentId;
    private Department department;
    private String joinDate;
    private Boolean isTeamLead;
    private Long reportingManagerId;
    private Employee reportingTo;
    private String reportingManagerName;

}
