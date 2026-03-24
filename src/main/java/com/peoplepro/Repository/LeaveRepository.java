package com.peoplepro.Repository;

import com.peoplepro.Entity.LeaveEntity;
import com.peoplepro.Utils.CommonSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;


@Repository
public interface LeaveRepository extends JpaRepository<LeaveEntity, Long>, JpaSpecificationExecutor<LeaveEntity> {

    Page findAllByEmployeeId(Long employeeId, CommonSpecification specification, Pageable pageable);

}
