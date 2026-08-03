package com.peoplepro.DataModel;

import com.peoplepro.Enum.EmployeeStatus;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import kals.com.core.model.Audit;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Employee extends Audit {

    private Long id;
    
    @NotBlank(message = "First name is mandatory")
    private String firstName;
    
    private String lastName;
    
    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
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
