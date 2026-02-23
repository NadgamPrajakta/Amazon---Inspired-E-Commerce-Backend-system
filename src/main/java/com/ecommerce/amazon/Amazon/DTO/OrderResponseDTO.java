package com.ecommerce.amazon.Amazon.DTO;

import java.util.List;

import com.ecommerce.amazon.Amazon.Enum.OrderStatus;

public class OrderResponseDTO {

    private int orderid;
    private String content;
    private double price;
    private OrderStatus status;
    private UserResponseDTO user;
    private AddressResponseDTO address;
    private List<OrderItemDTO> items;

    public int getOrderid() {
        return orderid;
    }
    public void setOrderid(int orderid) {
        this.orderid = orderid;
    }

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public UserResponseDTO getUser() {
        return user;
    }
    public void setUser(UserResponseDTO user) {
        this.user = user;
    }

    public AddressResponseDTO getAddress() {
        return address;
    }
    public void setAddress(AddressResponseDTO address) {
        this.address = address;
    }
	public OrderStatus getStatus() {
		return status;
	}
	public void setStatus(OrderStatus status) {
		this.status = status;
	}
	public List<OrderItemDTO> getItems() {
		return items;
	}
	public void setItems(List<OrderItemDTO> items) {
		this.items = items;
	}
    
    
}
