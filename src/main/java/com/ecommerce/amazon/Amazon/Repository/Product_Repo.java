package com.ecommerce.amazon.Amazon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.amazon.Amazon.Entities.Product;

public interface Product_Repo extends JpaRepository<Product, Integer> {

}
