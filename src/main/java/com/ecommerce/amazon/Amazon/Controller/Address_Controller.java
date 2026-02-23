package com.ecommerce.amazon.Amazon.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.amazon.Amazon.DTO.Address_DTO;
import com.ecommerce.amazon.Amazon.Entities.Address;
import com.ecommerce.amazon.Amazon.Service.Address_Service;

@RestController
@RequestMapping("/addresses")
public class Address_Controller {

    @Autowired
    private Address_Service service;

    // ADD ADDRESS
    @PostMapping("/add")
    public Address addAddress(@RequestBody Address address) {
        return service.addAddress(address);
    }

    // GET ALL ADDRESSES
    @GetMapping("/all")
    public List<Address_DTO> getAllAddresses() {
        return service.getAllAddresses();
    }
}

