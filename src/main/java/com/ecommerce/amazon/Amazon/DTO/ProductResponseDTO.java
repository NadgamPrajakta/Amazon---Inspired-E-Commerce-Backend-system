package com.ecommerce.amazon.Amazon.DTO;

public class ProductResponseDTO {

    private int productid;
    private String name;
    private double price;

    public int getProductid() {
        return productid;
    }
    public void setProductid(int productid) {
        this.productid = productid;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
}
