package com.peoplepro.Mapper;

import com.peoplepro.DataModel.Employee;
import com.peoplepro.Entity.EmployeeEntity;
import com.peoplepro.authservice.Mapper.BaseMapper;
import com.peoplepro.authservice.Util.UserUtils;
import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public abstract class EmployeeMapper implements BaseMapper<EmployeeEntity, Employee> {

    @Mapping(target = "department", ignore = true)
    @Mapping(target = "departmentName", source = "department.name")
    @Mapping(target = "departmentId", source = "department.id")
    @Mapping(target = "reportingManagerName ", source = "reportingTo.firstName")
    @Mapping(target = "reportingManagerId", source = "reportingTo.id")
    @Mapping(target = "reportingTo", ignore = true)
    public abstract Employee toDto(EmployeeEntity employeeEntity);

    @AfterMapping
    public void afterMappingToEmployee(@MappingTarget Employee employee, EmployeeEntity employeeEntity) {
        employee.setUserRole(UserUtils.getUserRoleFromSpringContext());
    }


}
