package com.ecommerce.amazon.Amazon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.amazon.Amazon.Entities.Order_p;

public interface Order_Repo extends JpaRepository<Order_p , Integer> {

}
