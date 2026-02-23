package com.ecommerce.amazon.Amazon.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.amazon.Amazon.Entities.Cart;

public interface Cart_Repo extends JpaRepository<Cart, Integer> {
	
    List<Cart> findByUserUserid(int userid);
}
