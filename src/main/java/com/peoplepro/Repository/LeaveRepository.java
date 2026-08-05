package com.peoplepro.Repository;

import com.peoplepro.Entity.LeaveEntity;
import io.kals.core.repository.AbstractBaseRepository;
import io.kals.core.specification.CommonSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


public interface LeaveRepository extends AbstractBaseRepository<LeaveEntity, Long> {

    Page<LeaveEntity> findAllByEmployeeId(Long employeeId, CommonSpecification<LeaveEntity> specification, Pageable pageable);

}
