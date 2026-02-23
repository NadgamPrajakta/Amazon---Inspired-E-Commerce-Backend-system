package com.ecommerce.amazon.Amazon.Entities;

import java.util.List;
import jakarta.persistence.*;

@Entity
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int addid;

    private String city;
    private String pincode;
    private String state;
    private String locality;
    private String landmark;

    // Many addresses → one user
    @ManyToOne
    @JoinColumn(name = "userid")
    private User user;

    // One address → many orders
    @OneToMany(mappedBy = "address")
    private List<Order_p> orders;

    public int getAddid() {
        return addid;
    }

    public void setAddid(int addid) {
        this.addid = addid;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getLocality() {
        return locality;
    }

    public void setLocality(String locality) {
        this.locality = locality;
    }

    public String getLandmark() {
        return landmark;
    }

    public void setLandmark(String landmark) {
        this.landmark = landmark;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public List<Order_p> getOrders() {
        return orders;
    }

    public void setOrders(List<Order_p> orders) {
        this.orders = orders;
    }
}
