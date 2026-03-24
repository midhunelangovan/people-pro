package com.peoplepro.Service;

import com.peoplepro.DataModel.Employee;
import com.peoplepro.Entity.EmployeeEntity;
import com.peoplepro.ExceptionHandler.Exceptions.ResourceNotFoundException;
import com.peoplepro.Mapper.EmployeeMapper;
import com.peoplepro.Repository.EmployeeRepository;
import com.peoplepro.UtilModel.PageResponse;
import com.peoplepro.Utils.CommonSpecification;
import com.peoplepro.Utils.PageUtil;
import com.peoplepro.authservice.Enum.AuthorizationConstants;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeService(EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }

    public PageResponse<Employee> getAllEmployeeList(String query, Pageable pageable) {

        pageable = pageable.withPage(PageUtil.calculatePageNumber(pageable));
        CommonSpecification<EmployeeEntity> specification = new CommonSpecification<>(query);

        Page<EmployeeEntity> employeeEntityPage = employeeRepository.findAll(specification, pageable);

        List<Employee> employeeList = employeeMapper.toDtoList(employeeEntityPage.getContent());
        PageResponse<Employee> employeePageResponse = new PageResponse<>();
        employeePageResponse.setContent(employeeList);
        employeePageResponse.setPage(PageUtil.buildPageResponse(employeeEntityPage));
        return employeePageResponse;

    }

    public Employee getEmployeeById(Long id) {
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(id);
        if (employeeEntity.isEmpty()) {
            throw new ResourceNotFoundException("EMP_001");
        }
        return employeeMapper.toDto(employeeEntity.get());
    }

    public Employee getMyEmployeeDetails() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Map<String, Object> details = (Map<String, Object>) authentication.getDetails();
        Integer id = (Integer) details.get(AuthorizationConstants.USER_ID.getField());
        Integer employeeId = (Integer) details.get(AuthorizationConstants.EMPLOYEE_ID.getField());
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(employeeId.longValue());
        if (employeeEntity.isEmpty()) {
            throw new ResourceNotFoundException("EMP_001");
        }
        return employeeMapper.toDto(employeeEntity.get());
    }

    public Employee createEmployee(Employee employee) {
        EmployeeEntity employeeEntity = employeeRepository.save(employeeMapper.toEntity(employee));
        return employeeMapper.toDto(employeeEntity);
    }

    public Employee updateEmployeeById(Employee employee, Long id) {
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(id);
        if (employeeEntity.isEmpty()) {
            throw new ResourceNotFoundException("EMP_001");
        }
        EmployeeEntity updatedEntity = employeeMapper.toEntity(employee);
        updatedEntity.setId(id);
        return employeeMapper.toDto(employeeRepository.save(updatedEntity));
    }

    public void deleteEmployeeById(Long id) {
        employeeRepository.deleteById(id);
    }

}
