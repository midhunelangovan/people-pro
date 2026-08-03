package com.peoplepro.Mapper;

import com.peoplepro.DataModel.Department;
import com.peoplepro.DataModel.Employee;
import com.peoplepro.Entity.DepartmentEntity;
import com.peoplepro.Entity.EmployeeEntity;
import kals.com.core.mapper.BaseMapper;
import org.mapstruct.AfterMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public interface  DepartmentMapper extends BaseMapper<DepartmentEntity, Department> {

    @AfterMapping
    default Department afterMappingToDto(@MappingTarget Department department, DepartmentEntity departmentEntity) {
        if (departmentEntity.getEmployees() != null) {
            List<Employee> employeeList = new ArrayList<>();
            for (EmployeeEntity employeeEntity : departmentEntity.getEmployees()) {
                Employee employee = new Employee();
                employee.setId(employeeEntity.getId());
                employee.setFirstName(employeeEntity.getFirstName());
                employee.setLastName(employeeEntity.getLastName());
                employee.setEmail(employeeEntity.getEmail());
                employee.setMobileNumber(employeeEntity.getMobileNumber());
                employee.setDesignation(employeeEntity.getDesignation());
                if(employeeEntity.getDepartment() != null) {
                    employee.setDepartmentName(employeeEntity.getDepartment().getName());
                    employee.setDepartmentId(employeeEntity.getDepartment().getId());
                }
                employee.setStatus(employeeEntity.getStatus());
                employeeList.add(employee);
            }
            department.setNoOfTeamMembers((long) employeeList.size());
            department.setEmployees(employeeList);
        }
        return department;
    }

}
