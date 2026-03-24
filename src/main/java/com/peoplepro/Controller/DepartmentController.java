package com.peoplepro.Controller;


import com.peoplepro.DataModel.Department;
import com.peoplepro.Service.DepartmentService;
import com.peoplepro.SummaryModel.DepartmentSummary;
import com.peoplepro.UtilModel.PageResponse;
import com.peoplepro.authservice.Constants.HeaderUtilConstants;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/department")
public class DepartmentController {

    private final DepartmentService departmentService;

    public DepartmentController(DepartmentService departmentService) {
        this.departmentService = departmentService;
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @GetMapping("")
    private ResponseEntity<PageResponse<Department>> getAllDepartments(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestParam(required = false, name = "q") String query,
            Pageable pageable
    ) {
        PageResponse<Department> departmentList = departmentService.getAllDepartment(query, pageable);
        return new ResponseEntity<>(departmentList, HttpStatus.OK);
    }

    //TODO - Implement this list view once after functionality is completed
    @GetMapping("/list-view")
    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_MEMBER')")
    public ResponseEntity<List<DepartmentSummary>> getAllDepartmentSummary(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestParam(required = false, name = "q") String query,
            Pageable pageable
    ) {
        List<DepartmentSummary> departmentList = departmentService.getAllDepartmentSummaryList(query, pageable);
        return new ResponseEntity<>(departmentList, HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @GetMapping("/{id}")
    public ResponseEntity<Department> getDepartmentById(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @PathVariable Long id
    ) {
        return new ResponseEntity<>(departmentService.getDepartmentById(id), HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @PostMapping("/create")
    public ResponseEntity<Department> createDepartment(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Department department
    ) {
        return new ResponseEntity<>(departmentService.createDepartment(department), HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_MEMBER')")
    @PutMapping("/update/{id}")
    public ResponseEntity<Department> updateDepartment(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Department department,
            @PathVariable Long id
    ) {
        return new ResponseEntity<>(departmentService.updateDepartment(department, id), HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDepartment(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @PathVariable Long id
    ) {
        departmentService.deleteDepartmentById(id);
        return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NO_CONTENT);
    }

}
