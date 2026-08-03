package com.peoplepro.DataModel;

import jakarta.validation.constraints.NotNull;
import kals.com.core.model.Audit;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Department extends Audit {

    private Long id;

    @NotNull(message = "Department name cannot be null")
    private String name;

    private String description;
    private Employee teamLead;
    private Long noOfTeamMembers;
    private List<Employee> employees;

}
