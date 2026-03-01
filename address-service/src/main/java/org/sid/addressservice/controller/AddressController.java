package org.sid.addressservice.controller;

import org.sid.addressservice.AddressMapper;
import org.sid.addressservice.dtos.AddressResponse;
import org.sid.addressservice.model.Address;
import org.sid.addressservice.service.AddresseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class AddressController {

    @Autowired
    AddresseService addresseService;
    @Autowired
    AddressMapper addresseMapper;

    private final RestTemplate restTemplate ;

    public AddressController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/address/{employeeId}")
    public ResponseEntity<AddressResponse> getAddressByEmployeeId(@PathVariable int employeeId){


        org.sid.addressservice.model.Address address = addresseService.getAddressByEmployeeId(employeeId);
        AddressResponse addressResponse = addresseMapper.toAddressDto(address);
        return ResponseEntity.ok(addressResponse);

    }
}
