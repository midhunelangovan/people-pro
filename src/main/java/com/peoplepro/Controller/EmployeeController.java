package com.peoplepro.Controller;

import com.peoplepro.DataModel.Employee;
import com.peoplepro.Service.EmployeeService;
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

import static com.peoplepro.authservice.Constants.HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping("")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<PageResponse<Employee>> getAllEmployee(
            @RequestHeader(value = HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestParam(name = "q", required = false) String query,
            Pageable pageable
    ) {
        return new ResponseEntity<>(employeeService.getAllEmployeeList(query, pageable), HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_LEAD')")
    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(
            @PathVariable Long id,
            @RequestHeader(name = HEADER_AUTHORIZATION_TOKEN) String authToken
    ) {
        Employee employee = employeeService.getEmployeeById(id);
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR','TEAM_LEAD','TEAM_MEMBER')")
    @GetMapping("/my-profile")
    public ResponseEntity<Employee> getMyEmployeeDetails(
            @RequestHeader(name = HEADER_AUTHORIZATION_TOKEN) String authToken
    ) {
        Employee employee = employeeService.getMyEmployeeDetails();
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @PostMapping("/create")
    public ResponseEntity<Employee> createEmployee(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Employee employee
    ) {
        Employee employeeResult = employeeService.createEmployee(employee);
        return new ResponseEntity<>(employeeResult, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @PutMapping("/update/{id}")
    public ResponseEntity<Employee> updateEmployee(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @RequestBody Employee employee,
            @PathVariable Long id
    ) {
        Employee employeeResult = employeeService.updateEmployeeById(employee, id);
        return new ResponseEntity<>(employeeResult, HttpStatus.CREATED);
    }

    @PreAuthorize("hasAnyRole('ADMIN','HR')")
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteEmployee(
            @RequestHeader(name = HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN) String authToken,
            @PathVariable Long id
    ) {
        employeeService.deleteEmployeeById(id);
        return new ResponseEntity<>((HttpHeaders) null, HttpStatus.NO_CONTENT);
    }

}
