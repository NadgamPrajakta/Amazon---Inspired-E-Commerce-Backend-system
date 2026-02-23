package com.ecommerce.amazon.Amazon.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecommerce.amazon.Amazon.Entities.Review;

public interface Review_Repo extends JpaRepository<Review, Integer > {

}
