package com.ecommerce.amazon.Amazon.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.amazon.Amazon.DTO.SellerResponseDTO;
import com.ecommerce.amazon.Amazon.Entities.Seller;
import com.ecommerce.amazon.Amazon.Service.Seller_Service;

@RestController
@RequestMapping("/sellers")
public class Seller_Controller {

    @Autowired
    private Seller_Service sellerService;

   
    @PostMapping("/add")
    public SellerResponseDTO createSeller(
            @RequestBody Seller seller) {

        return sellerService.createSeller(seller);
    }

   
    @GetMapping("/{sellerid}")
    public SellerResponseDTO getSellerById(
            @PathVariable int sellerid) {

        return sellerService.getSellerById(sellerid);
    }

    @GetMapping
    public List<SellerResponseDTO> getAllSellers() {

        return sellerService.getAllSellers();
    }
}
