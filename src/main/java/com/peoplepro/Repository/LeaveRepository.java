package com.peoplepro.Repository;

import com.peoplepro.Entity.LeaveEntity;
import kals.com.core.repository.AbstractBaseRepository;
import kals.com.core.specification.CommonSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface LeaveRepository extends AbstractBaseRepository<LeaveEntity, Long> {

    Page<LeaveEntity> findAllByEmployeeId(Long employeeId, CommonSpecification<LeaveEntity> specification, Pageable pageable);

}
