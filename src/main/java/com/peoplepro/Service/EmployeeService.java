package com.peoplepro.Service;

import com.peoplepro.DataModel.Employee;
import com.peoplepro.Entity.EmployeeEntity;
import com.peoplepro.Mapper.EmployeeMapper;
import com.peoplepro.Repository.EmployeeRepository;
import kals.com.core.exception.Exceptions.ResourceNotFoundException;
import kals.com.core.mapper.BaseMapper;
import kals.com.core.repository.AbstractBaseRepository;
import kals.com.core.service.AbstractCrudService;
import kals.com.core.utility.UserUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Slf4j
@Service
public class EmployeeService extends AbstractCrudService<EmployeeEntity, Employee, Long> {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeService(AbstractBaseRepository<EmployeeEntity, Long> repository, BaseMapper<EmployeeEntity, Employee> mapper, EmployeeRepository employeeRepository, EmployeeMapper employeeMapper) {
        super(repository, mapper);
        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;
    }


    public Employee getMyEmployeeDetails() {
        Long employeeId = UserUtil.getUserId();
        log.info("Fetching details for authenticated employee ID: {}", employeeId);
        Optional<EmployeeEntity> employeeEntity = employeeRepository.findById(employeeId);
        if (employeeEntity.isEmpty()) {
            throw new ResourceNotFoundException("EMP_001");
        }
        return employeeMapper.toDto(employeeEntity.get());
    }

    @Override
    public void beforeUpdate(Long id, Employee dto) {
        dto.setId(id);
    }

}
