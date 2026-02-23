package com.ecommerce.amazon.Amazon.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.Product_DTO;
import com.ecommerce.amazon.Amazon.Entities.Product;
import com.ecommerce.amazon.Amazon.Repository.Product_Repo;

@Service
public class Product_Service {

    @Autowired
    private Product_Repo productRepo;

    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    public List<Product_DTO> getAllProducts() {

        return productRepo.findAll().stream().map(product -> {

            Product_DTO dto = new Product_DTO();
            dto.setProductid(product.getProductid());
            dto.setName(product.getName());
            dto.setPrice(product.getPrice());
            dto.setStock(product.getStock());

            return dto;

        }).collect(Collectors.toList());
    }
}
