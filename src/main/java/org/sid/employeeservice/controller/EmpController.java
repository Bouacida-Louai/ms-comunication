package org.sid.employeeservice.controller;

import jdk.jfr.Registered;
import org.sid.employeeservice.Employee;
import org.sid.employeeservice.dtos.EmployeeResponse;
import org.sid.employeeservice.mapper.EmployeeMapper;
import org.sid.employeeservice.repositories.EmpRepository;
import org.sid.employeeservice.services.EmplyeeService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmpController {

    private final EmplyeeService emplyeeService;
    private final EmployeeMapper employeeMapper;

    public EmpController(EmplyeeService emplyeeService, EmployeeMapper employeeMapper) {
        this.emplyeeService = emplyeeService;
        this.employeeMapper = employeeMapper;
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeDetails(@PathVariable("id") int id){

        Employee employee = emplyeeService.getEmployeeById(id);
         EmployeeResponse employeeResponse=employeeMapper.toEmployeeDto(employee);

         return new ResponseEntity<>(employeeResponse, HttpStatus.OK);

    }

}
