package com.ecommerce.amazon.Amazon.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecommerce.amazon.Amazon.DTO.ReviewProductDTO;
import com.ecommerce.amazon.Amazon.DTO.ReviewResponseDTO;
import com.ecommerce.amazon.Amazon.DTO.ReviewUserDTO;
import com.ecommerce.amazon.Amazon.Entities.Product;
import com.ecommerce.amazon.Amazon.Entities.Review;
import com.ecommerce.amazon.Amazon.Entities.User;
import com.ecommerce.amazon.Amazon.Exception.BadRequestException;
import com.ecommerce.amazon.Amazon.Exception.ResourceNotFoundException;
import com.ecommerce.amazon.Amazon.Repository.Product_Repo;
import com.ecommerce.amazon.Amazon.Repository.Review_Repo;
import com.ecommerce.amazon.Amazon.Repository.User_Repo;

@Service
public class Review_Service {

    @Autowired
    private Review_Repo reviewRepo;

    @Autowired
    private User_Repo userRepo;

    @Autowired
    private Product_Repo productRepo;

    public ReviewResponseDTO addReview(Review review, int userid, int productid) {

        if (review == null) {
            throw new BadRequestException("Review data cannot be null");
        }

        User user = userRepo.findById(userid).orElse(null);
        if (user == null) {
            throw new ResourceNotFoundException("User not found with id: " + userid);
        }

        Product product = productRepo.findById(productid).orElse(null);
        if (product == null) {
            throw new ResourceNotFoundException("Product not found with id: " + productid);
        }

        if (review.getRating() < 1 || review.getRating() > 5) {
            throw new BadRequestException("Rating must be between 1 and 5");
        }

        review.setUser(user);
        review.setProduct(product);

        Review savedReview = reviewRepo.save(review);

        return convertToDTO(savedReview);
    }

    public List<ReviewResponseDTO> getAllReviews() {

        List<Review> reviews = reviewRepo.findAll();

        List<ReviewResponseDTO> responseList = new ArrayList<>();

        for (Review review : reviews) {
            responseList.add(convertToDTO(review));
        }

        return responseList;
    }

    public ReviewResponseDTO getReviewById(int reviewId) {

        Review review = reviewRepo.findById(reviewId).orElse(null);

        if (review == null) {
            throw new ResourceNotFoundException("Review not found with id: " + reviewId);
        }

        return convertToDTO(review);
    }
    
    private ReviewResponseDTO convertToDTO(Review review) {

        ReviewResponseDTO dto = new ReviewResponseDTO();
        dto.setReviewId(review.getReviewid());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());

        ReviewUserDTO userDTO = new ReviewUserDTO();
        userDTO.setUserId(review.getUser().getUserid());
        userDTO.setName(review.getUser().getName());

        ReviewProductDTO productDTO = new ReviewProductDTO();
        productDTO.setProductId(review.getProduct().getProductid());
        productDTO.setName(review.getProduct().getName());
        productDTO.setPrice(review.getProduct().getPrice());

        dto.setUser(userDTO);
        dto.setProduct(productDTO);

        return dto;
    }
}
