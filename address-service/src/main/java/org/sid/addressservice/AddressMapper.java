package org.sid.addressservice;

import org.sid.addressservice.dtos.AddressResponse;
import org.sid.addressservice.model.Address;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class AddressMapper {

        public AddressResponse toAddressDto(Address address) {
            AddressResponse addressResponse = new AddressResponse();
           BeanUtils.copyProperties(address,addressResponse);
            return addressResponse;

        }
}
