package com.ecommerce.amazon.Amazon.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.Address_DTO;
import com.ecommerce.amazon.Amazon.DTO.Order_DTO;
import com.ecommerce.amazon.Amazon.DTO.User_DTO;
import com.ecommerce.amazon.Amazon.Entities.User;
import com.ecommerce.amazon.Amazon.Repository.User_Repo;

@Service
public class User_Service {

    @Autowired
    private User_Repo repo;

    public User addUser(User user) {
        return repo.save(user);
    }

    public List<User_DTO> getAllUsers() {

        return repo.findAll().stream().map(user -> {

            User_DTO dto = new User_DTO();
            dto.setUserid(user.getUserid());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());

            List<Order_DTO> orders = user.getOrders().stream()
                .map(order -> {
                    Order_DTO o = new Order_DTO();
                    o.setOrderid(order.getOrderid());
                    o.setContent(order.getContent());
                    o.setPrice(order.getPrice());
                    o.setUserid(user.getUserid());
                    o.setAddid(order.getAddress().getAddid());
                    return o;
                }).collect(Collectors.toList());

            List<Address_DTO> addresses = user.getAddress().stream()
                .map(address -> {
                    Address_DTO a = new Address_DTO();
                    a.setAddid(address.getAddid());
                    a.setCity(address.getCity());
                    a.setLocality(address.getLocality());
                    a.setLandmark(address.getLandmark());
                    a.setPincode(address.getPincode());
                    a.setState(address.getState());
                    a.setUserid(user.getUserid());
                    return a;
                }).collect(Collectors.toList());

            dto.setOrders(orders);
            dto.setAddresses(addresses);

            return dto;

        }).collect(Collectors.toList());
    }
}
