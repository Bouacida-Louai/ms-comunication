package org.sid.employeeservice.controller;

import jdk.jfr.Registered;
import org.sid.employeeservice.AddressResponse;
import org.sid.employeeservice.Employee;
import org.sid.employeeservice.dtos.EmployeeResponse;
import org.sid.employeeservice.mapper.EmployeeMapper;
import org.sid.employeeservice.repositories.EmpRepository;
import org.sid.employeeservice.services.EmplyeeService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@RestController

public class EmpController {

    private final EmplyeeService emplyeeService;
    private final EmployeeMapper employeeMapper;
    private final WebClient webClient;

//    @Value("${address-service.base-url}")
//    private String baseUrl;

//    private final RestTemplate restTemplate;



    public EmpController(EmplyeeService emplyeeService, EmployeeMapper employeeMapper, WebClient webClient) {
        this.emplyeeService = emplyeeService;
        this.employeeMapper = employeeMapper;
        this.webClient = webClient;
    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeDetails(@PathVariable("id") int id){



        Employee employee = emplyeeService.getEmployeeById(id);
         EmployeeResponse employeeResponse=employeeMapper.toEmployeeDto(employee);
        AddressResponse addressResponse = webClient.get()
                .uri("/address/{id}", id)
                .accept(MediaType.APPLICATION_JSON)
                .retrieve()
                .bodyToMono(AddressResponse.class)
                .block();
        employeeResponse.setAddressResponse(addressResponse);
         return new ResponseEntity<>(employeeResponse, HttpStatus.OK);

    }

//    private AddressResponse caalingUsingRestTemplate(int id) {
//        AddressResponse addressResponse= restTemplate.getForObject(baseUrl+"/address/{id}", AddressResponse.class, id);
//        return addressResponse;
//    }

}
