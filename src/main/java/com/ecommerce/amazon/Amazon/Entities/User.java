package com.ecommerce.amazon.Amazon.Entities;

import java.time.LocalDateTime;
import java.util.List;
import jakarta.persistence.*;

@Entity
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int userid;

    private String name;
    private String email;
    
    private LocalDateTime uploadTime;

    // One user → many orders
    @OneToMany(mappedBy = "user")
    private List<Order_p> orders;

    // One user → many addresses
    @OneToMany(mappedBy = "user")
    private List<Address> address;

    // One user → many reviews
    @OneToMany(mappedBy = "user")
    private List<Review> reviews;

    public int getUserid() {
        return userid;
    }

    public void setUserid(int userid) {
        this.userid = userid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Order_p> getOrders() {
        return orders;
    }

    public void setOrders(List<Order_p> orders) {
        this.orders = orders;
    }

    public List<Address> getAddress() {
        return address;
    }

    public void setAddress(List<Address> address) {
        this.address = address;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

	public LocalDateTime getUploadTime() {
		return uploadTime;
	}

	public void setUploadTime(LocalDateTime uploadTime) {
		this.uploadTime = uploadTime;
	}
    
    
}
