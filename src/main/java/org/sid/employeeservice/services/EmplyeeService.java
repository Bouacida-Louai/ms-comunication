package org.sid.employeeservice.services;

import org.sid.employeeservice.AddressResponse;
import org.sid.employeeservice.Employee;
import org.sid.employeeservice.repositories.EmpRepository;
import org.springframework.stereotype.Service;

@Service
public class EmplyeeService {

    private final EmpRepository empRepository;


    public EmplyeeService(EmpRepository empRepository) {
        this.empRepository = empRepository;
    }

    public Employee getEmployeeById(int id) {

        Employee employee = empRepository.findById(id).get();
        return employee;

    }
}
