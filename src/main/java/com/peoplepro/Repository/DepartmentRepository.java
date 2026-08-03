package com.peoplepro.Repository;

import com.peoplepro.Entity.DepartmentEntity;
import com.peoplepro.SummaryModel.DepartmentSummary;
import kals.com.core.repository.AbstractBaseRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends AbstractBaseRepository<DepartmentEntity, Long> {

    DepartmentEntity findByName(String name);

    @Query("SELECT d.id AS id, " +
            "d.name AS name, " +
            "SIZE(d.employees) AS noOfTeamMembers, " +
            "CONCAT(d.teamLead.firstName, ' ', d.teamLead.lastName) AS teamLeadName " +
            "FROM DepartmentEntity d")
    List<DepartmentSummary> getDepartmentSummaryList();


}
