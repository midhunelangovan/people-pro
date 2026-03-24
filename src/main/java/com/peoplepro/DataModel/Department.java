package com.peoplepro.DataModel;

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
public class Department {

    private Long id;
    private String name;
    private String description;
    private Employee teamLead;
    private Long noOfTeamMembers;
    private List<Employee> employees;

}
