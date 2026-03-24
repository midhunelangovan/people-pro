package com.peoplepro.Service;

import com.peoplepro.DataModel.Department;
import com.peoplepro.Entity.DepartmentEntity;
import com.peoplepro.ExceptionHandler.Exceptions.DataIntegrityViolationException;
import com.peoplepro.ExceptionHandler.Exceptions.ResourceNotFoundException;
import com.peoplepro.Mapper.DepartmentMapper;
import com.peoplepro.Repository.DepartmentRepository;
import com.peoplepro.SummaryModel.DepartmentSummary;
import com.peoplepro.UtilModel.PageResponse;
import com.peoplepro.Utils.CommonSpecification;
import com.peoplepro.Utils.PageUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    private final DepartmentRepository departmentRepository;

    private final DepartmentMapper departmentMapper;

    public DepartmentService(DepartmentRepository departmentRepository, DepartmentMapper departmentMapper) {
        this.departmentRepository = departmentRepository;
        this.departmentMapper = departmentMapper;
    }

    //Get all departments with Pageable
    public PageResponse<Department> getAllDepartment(String query, Pageable pageable) {
        pageable = pageable.withPage(PageUtil.calculatePageNumber(pageable));
        CommonSpecification<DepartmentEntity> spec = new CommonSpecification<>(query);
        Page<DepartmentEntity> departmentEntityPage = departmentRepository.findAll(spec, pageable);
        List<Department> departments = departmentMapper.toDtoList(departmentEntityPage.getContent());
        PageResponse<Department> pageResponse = new PageResponse<>();
        pageResponse.setPage(PageUtil.buildPageResponse(departmentEntityPage));
        pageResponse.setContent(departments);
        return pageResponse;
    }

    public Department getDepartmentById(Long departmentId) {
        Optional<DepartmentEntity> departmentEntity = departmentRepository.findById(departmentId);
        return departmentEntity.map(departmentMapper::toDto).orElse(null);
    }

    public Department createDepartment(Department department) {
        if (departmentRepository.findByName(department.getName()) != null) {
            throw new ResourceNotFoundException("DEPT_001");
        }
        DepartmentEntity departmentEntity = departmentMapper.toEntity(department);
        return departmentMapper.toDto(departmentRepository.save(departmentEntity));
    }

    public Department updateDepartment(Department department, Long departmentId) {
        Optional<DepartmentEntity> existingDepartment = departmentRepository.findById(departmentId);
        if (existingDepartment.isEmpty()) {
            throw new ResourceNotFoundException("DEPT_003");
        }
        department.setId(departmentId);
        if (existingDepartment.get().getEmployees() != null) {
            department.setNoOfTeamMembers((long) existingDepartment.get().getEmployees().size());
        }
        return departmentMapper.toDto(departmentRepository.save(departmentMapper.toEntity(department)));
    }

    public void deleteDepartmentById(Long departmentId) {
        Optional<DepartmentEntity> departmentEntity = departmentRepository.findById(departmentId);
        if (departmentEntity.isPresent() && !departmentEntity.get().getEmployees().isEmpty()) {
            throw new DataIntegrityViolationException("DEPT_002");
        }
        departmentRepository.deleteById(departmentId);
    }

    public List<DepartmentSummary> getAllDepartmentSummaryList(String query, Pageable pageable) {
        return departmentRepository.getDepartmentSummaryList();
    }
}
