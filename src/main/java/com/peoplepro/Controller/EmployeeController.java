package com.peoplepro.Controller;

import com.peoplepro.DataModel.Employee;
import com.peoplepro.Entity.EmployeeEntity;
import com.peoplepro.Service.EmployeeService;
import io.kals.core.controller.implementation.AbstractRestApiController;
import io.kals.core.service.AbstractCrudService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static io.kals.core.constants.HeaderUtilConstants.HEADER_AUTHORIZATION_TOKEN;


@RestController
@RequestMapping("/employee")
public class EmployeeController extends AbstractRestApiController<EmployeeEntity, Employee, Long> {

    private final EmployeeService employeeService;

    protected EmployeeController(AbstractCrudService<EmployeeEntity, Employee, Long> service,
                                 EmployeeService employeeService) {
        super(service);
        this.employeeService = employeeService;
    }

    @GetMapping("/my-profile")
    public ResponseEntity<Employee> getMyEmployeeDetails(
            @RequestHeader(name = HEADER_AUTHORIZATION_TOKEN) String authToken) {
        Employee employee = employeeService.getMyEmployeeDetails();
        return new ResponseEntity<>(employee, HttpStatus.OK);
    }

}
