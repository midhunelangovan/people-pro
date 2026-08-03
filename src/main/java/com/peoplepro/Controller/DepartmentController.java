package com.peoplepro.Controller;


import com.peoplepro.DataModel.Department;
import com.peoplepro.Entity.DepartmentEntity;
import com.peoplepro.Service.DepartmentService;
import com.peoplepro.SummaryModel.DepartmentSummary;
import kals.com.core.controller.implementation.AbstractRestApiController;
import kals.com.core.service.AbstractCrudService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import lombok.extern.slf4j.Slf4j;

import java.util.List;


@Slf4j
@RestController
@RequestMapping("/department")
public class DepartmentController extends AbstractRestApiController<DepartmentEntity, Department, Long> {

    private final DepartmentService departmentService;

    protected DepartmentController(AbstractCrudService<DepartmentEntity, Department, Long> service, DepartmentService departmentService) {
        super(service);
        this.departmentService = departmentService;
    }

    @GetMapping("/summary")
    public ResponseEntity<DepartmentSummary> getDepartmentSummary() {
        log.info("Received request to fetch department summary");
        List<DepartmentSummary> summary = departmentService.getAllDepartmentSummaryList();
        return ResponseEntity.ok((DepartmentSummary) summary);
    }

}