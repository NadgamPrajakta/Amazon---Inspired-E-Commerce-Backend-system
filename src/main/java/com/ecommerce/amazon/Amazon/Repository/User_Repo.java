package com.ecommerce.amazon.Amazon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.amazon.Amazon.Entities.User;

public interface User_Repo extends JpaRepository<User, Integer> {

}
