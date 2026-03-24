package com.peoplepro.authservice.DataModel;

import com.peoplepro.DataModel.Employee;
import com.peoplepro.authservice.Enum.UserRole;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.ZonedDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
public class User {
    private Long id;
    private String userName;
    private String email;
    private String password;
    private UserRole role;
    private Long employeeId;
    private Boolean isActive;
    private ZonedDateTime lastLoginAt;
    private ZonedDateTime createdAt;
    private ZonedDateTime modifiedAt;
}
