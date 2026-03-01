package org.sid.employeeservice.mapper;

import org.sid.employeeservice.Employee;

import org.sid.employeeservice.dtos.EmployeeResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class EmployeeMapper {


    public EmployeeResponse toEmployeeDto(Employee employee) {
        EmployeeResponse employeeDto = new EmployeeResponse();
        BeanUtils.copyProperties(employee, employeeDto);
        return employeeDto;
    }

}
