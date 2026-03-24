package com.peoplepro.Mapper;

import com.peoplepro.DataModel.Department;
import com.peoplepro.DataModel.Employee;
import com.peoplepro.Entity.DepartmentEntity;
import com.peoplepro.Entity.EmployeeEntity;
import org.mapstruct.AfterMapping;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring", builder = @Builder(disableBuilder = true))
public abstract class DepartmentMapper {

    public abstract DepartmentEntity toEntity(Department department);

    @Mapping(target = "employees", ignore = true)
    @Mapping(target = "teamLead.department", ignore = true)
    public abstract Department toDto(DepartmentEntity departmentEntity);

    public abstract List<Department> toDtoList(List<DepartmentEntity> departmentEntityList);

    public abstract List<DepartmentEntity> toEntityList(List<Department> departmentList);

    @AfterMapping
    protected Department afterMappingToDto(@MappingTarget Department department, DepartmentEntity departmentEntity) {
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
