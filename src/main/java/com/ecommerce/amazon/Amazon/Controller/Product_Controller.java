package com.ecommerce.amazon.Amazon.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.amazon.Amazon.DTO.Product_DTO;
import com.ecommerce.amazon.Amazon.Entities.Product;
import com.ecommerce.amazon.Amazon.Service.Product_Service;

@RestController
public class Product_Controller {

    @Autowired
    private Product_Service service;

    @PostMapping("/add-product")
    public Product addProduct(@RequestBody Product product) {
        return service.addProduct(product);
    }

    @GetMapping("/get-all-products")
    public List<Product_DTO> getAllProducts() {
        return service.getAllProducts();
    }
}
