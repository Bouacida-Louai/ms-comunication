package org.sid.addressservice.service;

import org.sid.addressservice.model.Address;
import org.sid.addressservice.repositoru.AddresseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AddresseService {

    @Autowired
    AddresseRepo addresseRepo;

        public Address getAddressByEmployeeId(int employeeId) {
            return addresseRepo.findAddressByEmployeeId(employeeId);
        }

}
