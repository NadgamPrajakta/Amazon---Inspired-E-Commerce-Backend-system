package com.ecommerce.amazon.Amazon.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.amazon.Amazon.Entities.OrderItem;

public interface OrderItem_Repo extends JpaRepository<OrderItem, Integer> {

    List<OrderItem> findByOrderOrderid(int orderid);

    List<OrderItem> findBySellerSellerid(int sellerid);
}
