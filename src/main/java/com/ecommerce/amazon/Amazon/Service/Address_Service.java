package com.ecommerce.amazon.Amazon.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.Address_DTO;
import com.ecommerce.amazon.Amazon.Entities.Address;
import com.ecommerce.amazon.Amazon.Repository.Address_Repo;

@Service
public class Address_Service {

    @Autowired
    private Address_Repo addressRepo;

    public Address addAddress(Address address) {
        return addressRepo.save(address);
    }
    public List<Address_DTO> getAllAddresses() {

        return addressRepo.findAll()
                .stream()
                .map(address -> {

                    Address_DTO dto = new Address_DTO();
                    dto.setAddid(address.getAddid());
                    dto.setCity(address.getCity());
                    dto.setLocality(address.getLocality());
                    dto.setLandmark(address.getLandmark());
                    dto.setPincode(address.getPincode());
                    dto.setState(address.getState());

                    if (address.getUser() != null) {
                        dto.setUserid(address.getUser().getUserid());
                    }

                    return dto;

                }).collect(Collectors.toList());
    }
}
