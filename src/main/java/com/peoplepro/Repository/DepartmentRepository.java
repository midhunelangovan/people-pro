package com.peoplepro.Repository;

import com.peoplepro.Entity.DepartmentEntity;
import com.peoplepro.SummaryModel.DepartmentSummary;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<DepartmentEntity, Long>, JpaSpecificationExecutor<DepartmentEntity> {

    DepartmentEntity findByName(String name);

    @Query("SELECT d.id AS id, " +
            "d.name AS name, " +
            "SIZE(d.employees) AS noOfTeamMembers, " +
            "CONCAT(d.teamLead.firstName, ' ', d.teamLead.lastName) AS teamLeadName " +
            "FROM DepartmentEntity d")
    List<DepartmentSummary> getDepartmentSummaryList();


}
