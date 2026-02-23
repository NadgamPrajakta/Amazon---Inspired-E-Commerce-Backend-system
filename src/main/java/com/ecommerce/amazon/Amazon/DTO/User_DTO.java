package com.ecommerce.amazon.Amazon.DTO;

import java.util.List;

public class User_DTO {

    private int userid;
    private String name;
    private String email;

    private List<Order_DTO> orders;
    private List<Address_DTO> addresses;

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

    public List<Order_DTO> getOrders() {
        return orders;
    }

    public void setOrders(List<Order_DTO> orders) {
        this.orders = orders;
    }

    public List<Address_DTO> getAddresses() {
        return addresses;
    }

    public void setAddresses(List<Address_DTO> addresses) {
        this.addresses = addresses;
    }
}
