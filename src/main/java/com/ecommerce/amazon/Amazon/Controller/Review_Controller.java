package com.ecommerce.amazon.Amazon.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ecommerce.amazon.Amazon.DTO.ReviewResponseDTO;
import com.ecommerce.amazon.Amazon.Entities.Review;
import com.ecommerce.amazon.Amazon.Service.Review_Service;


@RestController
@RequestMapping("/reviews")
public class Review_Controller {

    @Autowired
    private Review_Service reviewService;

    @PostMapping("/add/{userid}/{productid}")
    public ReviewResponseDTO addReview(
            @RequestBody Review review,
            @PathVariable int userid,
            @PathVariable int productid) {

        return reviewService.addReview(review, userid, productid);
    }
    @GetMapping
    public List<ReviewResponseDTO> getAllReviews() {
        return reviewService.getAllReviews();
    }

   
    @GetMapping("/{id}")
    public ReviewResponseDTO getReviewById(@PathVariable int id) {
        return reviewService.getReviewById(id);
    }
}

