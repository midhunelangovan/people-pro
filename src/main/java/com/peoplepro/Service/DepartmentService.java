package com.peoplepro.Service;

import com.peoplepro.DataModel.Department;
import com.peoplepro.Entity.DepartmentEntity;
import com.peoplepro.Repository.DepartmentRepository;
import com.peoplepro.SummaryModel.DepartmentSummary;
import kals.com.core.mapper.BaseMapper;
import kals.com.core.repository.AbstractBaseRepository;
import kals.com.core.service.AbstractCrudService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


import java.util.List;

@Slf4j
@Service
public class DepartmentService extends AbstractCrudService<DepartmentEntity, Department, Long> {

    private final DepartmentRepository departmentRepository;

    public DepartmentService(AbstractBaseRepository<DepartmentEntity, Long> repository, BaseMapper<DepartmentEntity, Department> mapper, DepartmentRepository departmentRepository) {
        super(repository, mapper);
        this.departmentRepository = departmentRepository;
    }

    public List<DepartmentSummary> getAllDepartmentSummaryList() {
        log.info("Retrieving all department summary lists from database");
        return departmentRepository.getDepartmentSummaryList();
    }

    @Override
    public void beforeUpdate(Long id, Department dto) {
        dto.setId(id);
    }
}
