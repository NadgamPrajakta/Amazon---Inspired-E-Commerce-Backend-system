package com.ecommerce.amazon.Amazon.DTO;

public class ReviewResponseDTO {

    private int reviewId;                 // REQUIRED
    private int rating;                   // REQUIRED
    private String comment;               // REQUIRED

    private ReviewUserDTO user;            // REQUIRED
    private ReviewProductDTO product;      // REQUIRED

    // ===== setters & getters =====

    public int getReviewId() {
        return reviewId;
    }
    public void setReviewId(int reviewId) {
        this.reviewId = reviewId;
    }

    public int getRating() {
        return rating;
    }
    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getComment() {
        return comment;
    }
    public void setComment(String comment) {
        this.comment = comment;
    }

    public ReviewUserDTO getUser() {
        return user;
    }
    public void setUser(ReviewUserDTO user) {
        this.user = user;
    }

    public ReviewProductDTO getProduct() {
        return product;
    }
    public void setProduct(ReviewProductDTO product) {
        this.product = product;
    }
}
