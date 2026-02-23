package com.ecommerce.amazon.Amazon.Entities;

import java.util.List;

import com.ecommerce.amazon.Amazon.Enum.OrderStatus;

import jakarta.persistence.*;

@Entity
@Table(name = "orders")
public class Order_p {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int orderid;
    
    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private String content;
    private double price;

    // Many orders → one user
    @ManyToOne
    @JoinColumn(name = "userid")
    private User user;

    // Many orders → one address
    @ManyToOne
    @JoinColumn(name = "addid")
    private Address address;
    
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL)
    private List<OrderItem> items;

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

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

	public List<OrderItem> getItems() {
		return items;
	}

	public void setItems(List<OrderItem> items) {
		this.items = items;
	}

	public OrderStatus getStatus() {
		return status;
	}

	public void setStatus(OrderStatus status) {
		this.status = status;
	}
    
    
}

